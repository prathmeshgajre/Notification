package com.prathmesh.notificationapp.notification.service;

import com.prathmesh.notificationapp.notification.dto.NotificationRequest;
import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.entity.Notification;
import com.prathmesh.notificationapp.notification.enumtype.ChannelType;
import com.prathmesh.notificationapp.notification.enumtype.NotificationStatus;
import com.prathmesh.notificationapp.notification.repository.NotificationRepository;
import com.prathmesh.notificationapp.notification.strategy.EmailNotificationStrategy;
import com.prathmesh.notificationapp.notification.strategy.PushNotificationStrategy;
import com.prathmesh.notificationapp.notification.strategy.WhatsappNotificationStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final EmailNotificationStrategy emailStrategy;
    private final WhatsappNotificationStrategy whatsappStrategy;
    private final PushNotificationStrategy pushNotificationStrategy;

    @Override
    public NotificationResponse sendNotification(NotificationRequest request) {

        Notification notification = Notification.builder()
                .recipient(request.getRecipient())
                .channelType(request.getChannelType())
                .message(request.getMessage())
                .status(NotificationStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
        
        Notification saved = notificationRepository.save(notification);

        try {

            // STRATEGY EXECUTION

            if (request.getChannelType() == ChannelType.EMAIL) {
                emailStrategy.send(saved);
            }
            else if (request.getChannelType() == ChannelType.WHATSAPP) {
                whatsappStrategy.send(saved);
            }
            else if (request.getChannelType() == ChannelType.PUSH) {
                pushNotificationStrategy.send(saved);
            }

            saved.setStatus(NotificationStatus.SENT);

        } catch (Exception ex) {

            saved.setStatus(NotificationStatus.FAILED);
            saved.setErrorMessage(ex.getMessage());
        }

        notificationRepository.save(saved);

        return NotificationResponse.builder()
                .id(saved.getId())
                .recipient(saved.getRecipient())
                .channelType(saved.getChannelType())
                .message(saved.getMessage())
                .status(saved.getStatus())
                .createdAt(saved.getCreatedAt())
                .build();
    }
}