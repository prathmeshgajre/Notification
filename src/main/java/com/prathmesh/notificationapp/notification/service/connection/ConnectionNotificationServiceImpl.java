package com.prathmesh.notificationapp.notification.service.connection;

import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.entity.Notification;
import com.prathmesh.notificationapp.notification.enumtype.ChannelType;
import com.prathmesh.notificationapp.notification.enumtype.NotificationStatus;
import com.prathmesh.notificationapp.notification.enumtype.NotificationType;
import com.prathmesh.notificationapp.notification.repository.NotificationRepository;
import com.prathmesh.notificationapp.notification.repository.UserRepository;
import com.prathmesh.notificationapp.notification.service.AsyncNotificationService;
import com.prathmesh.notificationapp.notification.template.FileTemplateLoader;
import com.prathmesh.notificationapp.notification.template.TemplateEngine;
import com.prathmesh.notificationapp.notification.entity.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class ConnectionNotificationServiceImpl
        implements ConnectionNotificationService {

    private final UserRepository            userRepository;
    private final NotificationRepository   notificationRepository;
    private final FileTemplateLoader       fileTemplateLoader;
    private final TemplateEngine           templateEngine;
    private final AsyncNotificationService asyncNotificationService;

    @Override
    public NotificationResponse disconnectionWarning(
            DisconnectionWarningRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",           user.getName(),
                "connectionId",       request.getConnectionId(),
                "consumerNumber",     nullSafe(request.getConsumerNumber()),
                "outstandingAmount",  request.getOutstandingAmount(),
                "disconnectionDate",  request.getDisconnectionDate()
        );

        sendOnBothChannels(user,
                NotificationType.DISCONNECTION_WARNING,
                "Disconnection Warning - Mahadiscom",
                params);

        return buildResponse("Disconnection warning sent to user: "
                + user.getId());
    }

    @Override
    public NotificationResponse powerDisconnected(
            DisconnectionWarningRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",          user.getName(),
                "connectionId",      request.getConnectionId(),
                "consumerNumber",    nullSafe(request.getConsumerNumber()),
                "outstandingAmount", request.getOutstandingAmount()
        );

        sendOnBothChannels(user,
                NotificationType.POWER_DISCONNECTED,
                "Service Disconnected - Mahadiscom",
                params);

        return buildResponse("Power disconnected notification sent");
    }

    @Override
    public NotificationResponse powerReconnected(
            DisconnectionWarningRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",       user.getName(),
                "connectionId",   request.getConnectionId(),
                "consumerNumber", nullSafe(request.getConsumerNumber())
        );

        sendOnBothChannels(user,
                NotificationType.POWER_RECONNECTED,
                "Service Restored - Mahadiscom",
                params);

        return buildResponse("Power reconnected notification sent");
    }

    @Override
    public NotificationResponse newConnectionApproved(
            NewConnectionRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",           user.getName(),
                "applicationNumber",  request.getApplicationNumber(),
                "connectionId",       nullSafe(request.getConnectionId()),
                "approvalDate",       nullSafe(request.getApprovalDate()),
                "consumerName",       request.getConsumerName()
        );

        sendOnBothChannels(user,
                NotificationType.NEW_CONNECTION_APPROVED,
                "New Connection Approved - Mahadiscom",
                params);

        return buildResponse("New connection approved notification sent");
    }

    @Override
    public NotificationResponse newConnectionDocMissing(
            NewConnectionRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",          user.getName(),
                "applicationNumber", request.getApplicationNumber(),
                "consumerName",      request.getConsumerName(),
                "missingDocuments",  nullSafe(request.getMissingDocuments())
        );

        sendOnBothChannels(user,
                NotificationType.NEW_CONNECTION_DOC_MISSING,
                "Document Missing - New Connection - Mahadiscom",
                params);

        return buildResponse("Document missing notification sent");
    }

    @Override
    public NotificationResponse newConnectionRejected(
            NewConnectionRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",          user.getName(),
                "applicationNumber", request.getApplicationNumber(),
                "consumerName",      request.getConsumerName(),
                "rejectionReason",   nullSafe(request.getRejectionReason())
        );

        sendOnBothChannels(user,
                NotificationType.NEW_CONNECTION_REJECTED,
                "Connection Application Rejected - Mahadiscom",
                params);

        return buildResponse("Connection rejected notification sent");
    }

    @Override
    public NotificationResponse connectionPermanentlyClosed(
            DisconnectionWarningRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",       user.getName(),
                "connectionId",   request.getConnectionId(),
                "consumerNumber", nullSafe(request.getConsumerNumber())
        );

        sendOnBothChannels(user,
                NotificationType.CONNECTION_PERMANENTLY_CLOSED,
                "Connection Permanently Closed - Mahadiscom",
                params);

        return buildResponse("Connection closed notification sent");
    }

    @Override
    public NotificationResponse tempConnectionExpiryReminder(
            TempConnectionRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",             user.getName(),
                "connectionId",         request.getConnectionId(),
                "expiryDate",           request.getExpiryDate(),
                "daysLeft",             request.getDaysLeft(),
                "purposeOfConnection",  nullSafe(request.getPurposeOfConnection())
        );

        sendOnBothChannels(user,
                NotificationType.TEMP_CONNECTION_EXPIRY_REMINDER,
                "Temporary Connection Expiry Reminder - Mahadiscom",
                params);

        return buildResponse("Temp connection expiry reminder sent");
    }

    // ─── Private Helpers ──────────────────────────────────────────────────

    private void sendOnBothChannels(User user, NotificationType type,
                                    String subject,
                                    Map<String, String> params) {
        sendOnChannel(user, ChannelType.EMAIL,    type, subject, params);
        sendOnChannel(user, ChannelType.WHATSAPP, type, subject, params);
    }

    private void sendOnChannel(User user, ChannelType channel,
                               NotificationType type, String subject,
                               Map<String, String> params) {

        String recipient = channel == ChannelType.EMAIL
                ? user.getEmail()
                : user.getPhoneNumber();

        if (recipient == null || recipient.isBlank()) {
            log.warn("Skipping {} — no {} for user {}",
                    type, channel, user.getId());
            return;
        }

        try {
            String rawTemplate  = fileTemplateLoader.load(type, channel);
            String finalMessage = templateEngine.process(rawTemplate, params);

            Notification notification = Notification.builder()
                    .recipient(recipient)
                    .channelType(channel)
                    .message(finalMessage)
                    .status(NotificationStatus.PENDING)
                    .createdAt(LocalDateTime.now())
                    .build();

            Notification saved = notificationRepository.save(notification);
            asyncNotificationService.sendAsync(saved, subject);

            log.info("Queued | User: {} | Channel: {} | Type: {}",
                    user.getId(), channel, type);

        } catch (Exception ex) {
            log.error("Failed | User: {} | Type: {} | Reason: {}",
                    user.getId(), type, ex.getMessage());
        }
    }

    private User getUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException(
                        "User not found: " + userId));
    }

    private NotificationResponse buildResponse(String message) {
        return NotificationResponse.builder()
                .message(message)
                .status(NotificationStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
    }

    private String nullSafe(String value) {
        return value != null ? value : "N/A";
    }
}