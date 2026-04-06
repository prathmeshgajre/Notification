package com.prathmesh.notificationapp.notification.service;

import com.prathmesh.notificationapp.notification.dto.BulkNotificationRequest;
import com.prathmesh.notificationapp.notification.dto.BulkNotificationResponse;
import com.prathmesh.notificationapp.notification.entity.Notification;
import com.prathmesh.notificationapp.notification.entity.ScheduledNotification;
import com.prathmesh.notificationapp.notification.entity.User;
import com.prathmesh.notificationapp.notification.enumtype.ChannelType;
import com.prathmesh.notificationapp.notification.enumtype.NotificationStatus;
import com.prathmesh.notificationapp.notification.repository.NotificationRepository;
import com.prathmesh.notificationapp.notification.repository.ScheduledNotificationRepository;
import com.prathmesh.notificationapp.notification.repository.UserRepository;
import com.prathmesh.notificationapp.notification.strategy.EmailNotificationStrategy;
import com.prathmesh.notificationapp.notification.strategy.WhatsappNotificationStrategy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class BulkNotificationServiceImpl implements BulkNotificationService{

    private final UserRepository userRepository;
    private final NotificationRepository notificationRepository;
    private final ScheduledNotificationRepository scheduledNotificationRepository;
    private final EmailNotificationStrategy emailNotificationStrategy;
    private final WhatsappNotificationStrategy whatsappNotificationStrategy;


    @Override
    public BulkNotificationResponse sendBulkNotification(BulkNotificationRequest request) {

        if (request.getScheduledAt() != null && request.getScheduledAt().isAfter(LocalDateTime.now())){

            ScheduledNotification scheduledNotification = ScheduledNotification.builder()
                    .userIds(request.getUserIds().stream()
                            .map(String::valueOf)
                            .collect(Collectors.joining(",")))
                    .message(request.getMessage())
                    .subject(request.getSubject())
                    .scheduledAt(request.getScheduledAt())
                    .processed(false)
                    .createdAt(LocalDateTime.now())
                    .build();

            scheduledNotificationRepository.save(scheduledNotification);

            log.info("Bulk notification scheduled for: {}", request.getScheduledAt());

            return BulkNotificationResponse.builder()
                    .totalUsers(request.getUserIds().size())
                    .successCount(0)
                    .failedCount(0)
                    .status("SCHEDULED")
                    .scheduledAt(request.getScheduledAt().toString())
                    .build();
        }

        List<User> users = userRepository.findAllByIdIn(request.getUserIds());

        AtomicInteger success = new AtomicInteger(0);
        AtomicInteger failed = new AtomicInteger(0);

        for (User user : users) {

            List<ChannelType> channels = resolveChannels(user);

            for (ChannelType channel : channels){
                Notification notification = Notification.builder()
                        .recipient(channel == ChannelType.EMAIL
                        ? user.getEmail() : user.getPhoneNumber())
                        .channelType(channel)
                        .message(request.getMessage())
                        .status(NotificationStatus.PENDING)
                        .createdAt(LocalDateTime.now())
                        .build();

                Notification saved = notificationRepository.save(notification);

                try {
                    if (channel == ChannelType.EMAIL){
                        emailNotificationStrategy.send(saved);
                    } else if (channel == ChannelType.WHATSAPP) {
                        whatsappNotificationStrategy.send(saved);
                    }
                    saved.setStatus(NotificationStatus.SENT);
                    success.incrementAndGet();
                    log.info("Sent via {} to user: {}", channel, user.getId());

                } catch (Exception ex){
                    saved.setStatus(NotificationStatus.FAILED);
                    saved.setErrorMessage(ex.getMessage());
                    failed.incrementAndGet();
                    log.error("Failed via {} to user: {} | Reason: {}",
                            channel, user.getId(), ex.getMessage());
                }

                notificationRepository.save(saved);
            }
        }

        return BulkNotificationResponse.builder()
                .totalUsers(users.size())
                .successCount(success.get())
                .failedCount(failed.get())
                .status("SENT")
                .scheduledAt(null)
                .build();
    }

    private List<ChannelType> resolveChannels(User user){
        if (user.getPreferredChannel() != null) {
            return List.of(user.getPreferredChannel());
        }
        return List.of(ChannelType.EMAIL, ChannelType.WHATSAPP);
    }
}
