package com.prathmesh.notificationapp.notification.service;

import com.prathmesh.notificationapp.notification.dto.NotificationRequest;
import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.entity.Notification;
import com.prathmesh.notificationapp.notification.enumtype.NotificationStatus;
import com.prathmesh.notificationapp.notification.enumtype.NotificationType;
import com.prathmesh.notificationapp.notification.repository.NotificationRepository;
import com.prathmesh.notificationapp.notification.strategy.EmailNotificationStrategy;
import com.prathmesh.notificationapp.notification.strategy.PushNotificationStrategy;
import com.prathmesh.notificationapp.notification.strategy.WhatsappNotificationStrategy;
import com.prathmesh.notificationapp.notification.template.FileTemplateLoader;
import com.prathmesh.notificationapp.notification.template.TemplateEngine;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final FileTemplateLoader fileTemplateLoader;
    private final TemplateEngine templateEngine;
    private final AsyncNotificationService asyncNotificationService;
    private final EmailNotificationStrategy emailStrategy;
    private final WhatsappNotificationStrategy whatsappStrategy;
    private final PushNotificationStrategy pushNotificationStrategy;

    @Override
    public NotificationResponse sendNotification(NotificationRequest request) {

        // Step 1 — Load template file
        String rawTemplate = fileTemplateLoader.load(
                request.getTemplateName(), request.getChannelType());

        // Step 2 — Replace placeholders (throws 400 if any missing)
        String finalMessage = templateEngine.process(
                rawTemplate, request.getData());

        // Step 3 — Resolve email subject
        String subject = resolveSubject(request.getTemplateName());

        Notification notification = Notification.builder()
                .recipient(request.getRecipient())
                .channelType(request.getChannelType())
                .message(request.getMessage())
                .status(NotificationStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
        
        Notification saved = notificationRepository.save(notification);

        // Step 5 — Hand off to async service (HTTP returns immediately)
        asyncNotificationService.sendAsync(saved, subject);

        log.info("Queued | ID: {} | Channel: {} | To: {}",
                saved.getId(), request.getChannelType(), request.getRecipient());


        return NotificationResponse.builder()
                .id(saved.getId())
                .recipient(saved.getRecipient())
                .channelType(saved.getChannelType())
                .message(saved.getMessage())
                .status(saved.getStatus())
                .createdAt(saved.getCreatedAt())
                .build();
    }

    private String resolveSubject(NotificationType type) {
        return switch (type) {
            case PLANNED_OUTAGE -> "Power Outage Notice - Mahadiscom";
            case UNPLANNED_OUTAGE -> "Power Outage Notice - Mahadiscom";
            case BILL_GENERATED -> "Electricity Bill Generated - Mahadiscom";
            case PAYMENT_SUCCESSFUL -> "Payment Confirmed - Mahadiscom";
            case PAYMENT_FAILED -> "Payment Failed - Mahadiscom";
            case BILL_DUE_REMINDER -> "Bill Due Reminder - Mahadiscom";
            case LATE_PAYMENT_PENALTY -> "Late Payment Penalty - Mahadiscom";
            case USER_REGISTRATION -> "Welcome to Mahadiscom!";
            case OTP_VERIFICATION -> "Your OTP - Mahadiscom";
            case MAINTENANCE_NOTICE -> "Scheduled Maintenance - Mahadiscom";
            case DISCONNECTION_WARNING -> "Disconnection Warning - Mahadiscom";
            case SERVICE_DISCONNECTED -> "Service Disconnected - Mahadiscom";
            case SERVICE_RECONNECTED -> "Service Restored - Mahadiscom";
            case COMPLAINT_REGISTERED -> "Complaint Registered - Mahadiscom";
            case COMPLAINT_RESOLVED -> "Complaint Resolved - Mahadiscom";
            case BILL_RECEIPT -> "Payment Receipt - Mahadiscom";

            default -> "Notification - Mahadiscom";
        };
    }
}