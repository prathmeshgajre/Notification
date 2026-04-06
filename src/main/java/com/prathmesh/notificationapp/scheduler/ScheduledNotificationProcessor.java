package com.prathmesh.notificationapp.scheduler;

import com.prathmesh.notificationapp.notification.dto.BulkNotificationRequest;
import com.prathmesh.notificationapp.notification.entity.ScheduledNotification;
import com.prathmesh.notificationapp.notification.repository.ScheduledNotificationRepository;
import com.prathmesh.notificationapp.notification.service.BulkNotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Slf4j
public class ScheduledNotificationProcessor {

    private final ScheduledNotificationRepository scheduledNotificationRepository;
    private final BulkNotificationService bulkNotificationService;

    @Scheduled(fixedRate = 60000)
    public void processPendingNotifications(){

        List<ScheduledNotification> pending = scheduledNotificationRepository.findAllByProcessedFalseAndScheduledAtBefore(LocalDateTime.now());

        if (pending.isEmpty()){
            return;
        }

        log.info("Found {} scheduled notifications to process", pending.size());

        for (ScheduledNotification scheduledNotification : pending) {

            try {

                List<Long> userIds = Arrays.stream(scheduledNotification.getUserIds().split(","))
                        .map(Long::parseLong)
                        .collect(Collectors.toList());

                BulkNotificationRequest request = new BulkNotificationRequest();
                request.setUserIds(userIds);
                request.setMessage(scheduledNotification.getMessage());
                request.setSubject(scheduledNotification.getSubject());
                request.setScheduledAt(null);

                bulkNotificationService.sendBulkNotification(request);

                scheduledNotification.setProcessed(true);
                scheduledNotificationRepository.save(scheduledNotification);

                log.info("Scheduled notification {} processed successfully", scheduledNotification.getId());

            } catch (Exception ex){
                log.error("Failed to process scheduled notification {}: {}",
                        scheduledNotification.getId(), ex.getMessage());
            }
        }
    }
}