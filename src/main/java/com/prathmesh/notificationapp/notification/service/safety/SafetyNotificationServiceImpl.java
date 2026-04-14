package com.prathmesh.notificationapp.notification.service.safety;

import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.dto.safety.SafetyAlertRequest;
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
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class SafetyNotificationServiceImpl implements SafetyNotificationService {

    private final UserRepository           userRepository;
    private final NotificationRepository   notificationRepository;
    private final FileTemplateLoader       fileTemplateLoader;
    private final TemplateEngine           templateEngine;
    private final AsyncNotificationService asyncNotificationService;

    // ─── Safety alerts are CRITICAL ───────────────────────────────────────
    // Always send on BOTH channels to ALL affected users immediately

    @Override
    public NotificationResponse electricPoleDanger(SafetyAlertRequest request) {

        Map<String, String> params = Map.of(
                "location",        request.getLocation(),
                "description",     request.getDescription(),
                "nearestLandmark", nullSafe(request.getNearestLandmark()),
                "helplineNumber",  nullSafe(request.getHelplineNumber()),
                "reportedBy",      request.getReportedBy()
        );

        sendToAffectedUsers(request,
                NotificationType.ELECTRIC_POLE_DANGER,
                "SAFETY ALERT - Electric Pole Danger - Mahadiscom",
                params);

        return buildResponse("Electric pole danger alert sent to all affected users");
    }

    @Override
    public NotificationResponse fallenLiveWire(SafetyAlertRequest request) {

        Map<String, String> params = Map.of(
                "location",        request.getLocation(),
                "description",     request.getDescription(),
                "nearestLandmark", nullSafe(request.getNearestLandmark()),
                "helplineNumber",  nullSafe(request.getHelplineNumber()),
                "reportedBy",      request.getReportedBy()
        );

        sendToAffectedUsers(request,
                NotificationType.FALLEN_LIVE_WIRE,
                "EMERGENCY - Fallen Live Wire Alert - Mahadiscom",
                params);

        return buildResponse("Live wire alert sent to all affected users");
    }

    @Override
    public NotificationResponse transformerLeakage(SafetyAlertRequest request) {

        Map<String, String> params = Map.of(
                "location",        request.getLocation(),
                "description",     request.getDescription(),
                "nearestLandmark", nullSafe(request.getNearestLandmark()),
                "helplineNumber",  nullSafe(request.getHelplineNumber()),
                "reportedBy",      request.getReportedBy()
        );

        sendToAffectedUsers(request,
                NotificationType.TRANSFORMER_LEAKAGE,
                "Safety Alert - Transformer Leakage - Mahadiscom",
                params);

        return buildResponse("Transformer leakage alert sent");
    }

    @Override
    public NotificationResponse fireHazard(SafetyAlertRequest request) {

        Map<String, String> params = Map.of(
                "location",        request.getLocation(),
                "description",     request.getDescription(),
                "nearestLandmark", nullSafe(request.getNearestLandmark()),
                "helplineNumber",  nullSafe(request.getHelplineNumber()),
                "reportedBy",      request.getReportedBy()
        );

        sendToAffectedUsers(request,
                NotificationType.FIRE_SHORT_CIRCUIT,
                "EMERGENCY - Fire/Short Circuit Alert - Mahadiscom",
                params);

        return buildResponse("Fire hazard alert sent");
    }

    @Override
    public NotificationResponse weatherSafetyAdvisory(SafetyAlertRequest request) {

        Map<String, String> params = Map.of(
                "location",        request.getLocation(),
                "description",     request.getDescription(),
                "nearestLandmark", nullSafe(request.getNearestLandmark()),
                "helplineNumber",  nullSafe(request.getHelplineNumber()),
                "reportedBy",      request.getReportedBy()
        );

        sendToAffectedUsers(request,
                NotificationType.WEATHER_SAFETY_ADVISORY,
                "Weather Safety Advisory - Mahadiscom",
                params);

        return buildResponse("Weather advisory sent");
    }

    // ─── Private Helpers ──────────────────────────────────────────────────

    /**
     * Safety alerts go to ALL affected users on BOTH channels.
     * affectedUserIds list is passed by Admin/Safety module.
     */
    private void sendToAffectedUsers(SafetyAlertRequest request,
                                     NotificationType type,
                                     String subject,
                                     Map<String, String> params) {

        if (request.getAffectedUserIds() == null
                || request.getAffectedUserIds().isEmpty()) {
            log.warn("No affected user IDs provided for safety alert: {}", type);
            return;
        }

        List<User> users = userRepository.findAllByIdIn(
                request.getAffectedUserIds());

        log.info("Sending CRITICAL safety alert [{}] to {} users",
                type, users.size());

        for (User user : users) {
            // EMAIL
            sendOnChannel(user, ChannelType.EMAIL, type, subject, params);
            // WHATSAPP — safety always on both
            sendOnChannel(user, ChannelType.WHATSAPP, type, subject, params);
        }
    }

    private void sendOnChannel(User user,
                               ChannelType channel,
                               NotificationType type,
                               String subject,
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
            String rawTemplate = fileTemplateLoader.load(type, channel);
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

            log.info("Safety alert queued | User: {} | Channel: {} | Type: {}",
                    user.getId(), channel, type);

        } catch (Exception ex) {
            log.error("Failed to queue safety alert | User: {} | Reason: {}",
                    user.getId(), ex.getMessage());
        }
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