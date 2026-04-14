package com.prathmesh.notificationapp.notification.service;

import com.prathmesh.notificationapp.notification.entity.Notification;
import com.prathmesh.notificationapp.notification.enumtype.ChannelType;
import com.prathmesh.notificationapp.notification.enumtype.NotificationStatus;
import com.prathmesh.notificationapp.notification.factory.NotificationStrategyFactory;
import com.prathmesh.notificationapp.notification.repository.NotificationRepository;
import com.prathmesh.notificationapp.notification.strategy.EmailNotificationStrategy;
import com.prathmesh.notificationapp.notification.strategy.NotificationStrategy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AsyncNotificationServiceImpl implements AsyncNotificationService{

    private final NotificationStrategyFactory strategyFactory;
    private final NotificationRepository notificationRepository;

    @Async("notificationExecutor")
    @Retryable(
            retryFor = Exception.class,
            maxAttempts = 3,
            backoff = @Backoff(delay = 2000, multiplier = 2.0)
    )
    @Override
    public void sendAsync(Notification notification, String subject) {

        log.info("Sending | ID: {} | Channel: {} | To: {} | Thread: {}",
                notification.getId(),
                notification.getChannelType(),
                notification.getRecipient(),
                Thread.currentThread().getName());

        NotificationStrategy strategy =
                strategyFactory.getStrategy(notification.getChannelType());

        if (notification.getChannelType() == ChannelType.EMAIL
                && strategy instanceof EmailNotificationStrategy emailStrategy) {
            emailStrategy.sendWithSubject(notification, subject);
        } else {
            strategy.send(notification);
        }

        notification.setStatus(NotificationStatus.SENT);
        notificationRepository.save(notification);

        log.info("Sent | ID: {} | Channel: {}",
                notification.getId(), notification.getChannelType());
    }

    // Called automatically when all 3 retries are exhausted
    @Recover
    public void recover(Exception ex,
                        Notification notification,
                        String subject) {

        log.error("All retries exhausted | ID: {} | To: {} | Reason: {}",
                notification.getId(),
                notification.getRecipient(),
                ex.getMessage());

        notification.setStatus(NotificationStatus.FAILED);
        notification.setErrorMessage(
                "Failed after 3 attempts. Last error: " + ex.getMessage());
        notificationRepository.save(notification);
    }
}
