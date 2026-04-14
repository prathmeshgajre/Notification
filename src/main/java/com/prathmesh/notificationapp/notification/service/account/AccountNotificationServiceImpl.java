package com.prathmesh.notificationapp.notification.service.account;

import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.dto.account.AccountAlertRequest;
import com.prathmesh.notificationapp.notification.entity.Notification;
import com.prathmesh.notificationapp.notification.enumtype.ChannelType;
import com.prathmesh.notificationapp.notification.enumtype.NotificationStatus;
import com.prathmesh.notificationapp.notification.enumtype.NotificationType;
import com.prathmesh.notificationapp.notification.repository.NotificationRepository;
import com.prathmesh.notificationapp.notification.service.AsyncNotificationService;
import com.prathmesh.notificationapp.notification.template.FileTemplateLoader;
import com.prathmesh.notificationapp.notification.template.TemplateEngine;
import com.prathmesh.notificationapp.notification.entity.User;
import com.prathmesh.notificationapp.notification.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountNotificationServiceImpl
        implements AccountNotificationService {

    private final UserRepository           userRepository;
    private final NotificationRepository   notificationRepository;
    private final FileTemplateLoader       fileTemplateLoader;
    private final TemplateEngine           templateEngine;
    private final AsyncNotificationService asyncNotificationService;

    @Override
    public NotificationResponse newDeviceLogin(AccountAlertRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",       user.getName(),
                "deviceInfo",     nullSafe(request.getDeviceInfo()),
                "loginTime",      nullSafe(request.getLoginTime()),
                "loginLocation",  nullSafe(request.getLoginLocation())
        );

        // Security alert — both channels immediately
        sendOnBothChannels(user,
                NotificationType.NEW_DEVICE_LOGIN,
                "Security Alert - New Device Login - Mahadiscom",
                params);

        return buildResponse("New device login alert sent");
    }

    @Override
    public NotificationResponse kycPending(AccountAlertRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",     user.getName(),
                "connectionId", nullSafe(request.getConnectionId())
        );

        sendOnBothChannels(user,
                NotificationType.KYC_PENDING,
                "KYC Pending - Mahadiscom",
                params);

        return buildResponse("KYC pending notification sent");
    }

    @Override
    public NotificationResponse kycExpiring(AccountAlertRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",       user.getName(),
                "kycExpiryDate",  nullSafe(request.getKycExpiryDate()),
                "daysLeft",       nullSafe(request.getDaysLeft()),
                "connectionId",   nullSafe(request.getConnectionId())
        );

        sendOnBothChannels(user,
                NotificationType.KYC_EXPIRING,
                "KYC Expiring Soon - Mahadiscom",
                params);

        return buildResponse("KYC expiry notification sent");
    }

    @Override
    public NotificationResponse addressProofExpired(
            AccountAlertRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",      user.getName(),
                "documentType",  nullSafe(request.getDocumentType()),
                "expiryDate",    nullSafe(request.getExpiryDate()),
                "daysLeft",      nullSafe(request.getDaysLeft())
        );

        sendOnBothChannels(user,
                NotificationType.ADDRESS_PROOF_EXPIRED,
                "Address Proof Expired - Mahadiscom",
                params);

        return buildResponse("Address proof expired notification sent");
    }

    @Override
    public NotificationResponse idProofExpired(AccountAlertRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",     user.getName(),
                "documentType", nullSafe(request.getDocumentType()),
                "expiryDate",   nullSafe(request.getExpiryDate()),
                "daysLeft",     nullSafe(request.getDaysLeft())
        );

        sendOnBothChannels(user,
                NotificationType.ID_PROOF_EXPIRED,
                "ID Proof Expired - Mahadiscom",
                params);

        return buildResponse("ID proof expired notification sent");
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
            log.warn("⚠️ Skipping {} — no {} for user {}",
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

            log.info("✅ Queued | User: {} | Channel: {} | Type: {}",
                    user.getId(), channel, type);

        } catch (Exception ex) {
            log.error("❌ Failed | User: {} | Type: {} | Reason: {}",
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