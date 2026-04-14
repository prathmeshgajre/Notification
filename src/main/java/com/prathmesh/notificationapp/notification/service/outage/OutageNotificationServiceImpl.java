package com.prathmesh.notificationapp.notification.service.outage;

import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.dto.outage.*;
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
public class OutageNotificationServiceImpl
        implements OutageNotificationService {

    private final UserRepository           userRepository;
    private final NotificationRepository   notificationRepository;
    private final FileTemplateLoader       fileTemplateLoader;
    private final TemplateEngine           templateEngine;
    private final AsyncNotificationService asyncNotificationService;

    @Override
    public NotificationResponse plannedOutage(PlannedOutageRequest request) {

        Map<String, String> params = Map.of(
                "areaName",     request.getAreaName(),
                "date",         request.getDate(),
                "startTime",    request.getStartTime(),
                "endTime",      request.getEndTime(),
                "reason",       request.getReason()
        );

        sendToAffectedUsers(request.getAffectedUserIds(),
                NotificationType.PLANNED_OUTAGE,
                "Planned Power Outage - Mahadiscom",
                params);

        return buildResponse("Planned outage notification sent to "
                + sizeOf(request.getAffectedUserIds()) + " users");
    }

    @Override
    public NotificationResponse unplannedOutage(PlannedOutageRequest request) {

        Map<String, String> params = Map.of(
                "areaName",  request.getAreaName(),
                "reason",    request.getReason(),
                "startTime", request.getStartTime(),
                "date",      request.getDate(),
                "endTime",   nullSafe(request.getEndTime())
        );

        sendToAffectedUsers(request.getAffectedUserIds(),
                NotificationType.UNPLANNED_OUTAGE,
                "Power Outage Alert - Mahadiscom",
                params);

        return buildResponse("Unplanned outage notification sent");
    }

    @Override
    public NotificationResponse powerRestoration(PlannedOutageRequest request) {

        Map<String, String> params = Map.of(
                "areaName",  request.getAreaName(),
                "startTime", request.getStartTime(),
                "date",      request.getDate(),
                "reason",    nullSafe(request.getReason()),
                "endTime",   nullSafe(request.getEndTime())
        );

        sendToAffectedUsers(request.getAffectedUserIds(),
                NotificationType.POWER_RESTORATION,
                "Power Restored - Mahadiscom",
                params);

        return buildResponse("Power restoration notification sent");
    }

    @Override
    public NotificationResponse loadSheddingAlert(PlannedOutageRequest request) {

        Map<String, String> params = Map.of(
                "areaName",  request.getAreaName(),
                "date",      request.getDate(),
                "startTime", request.getStartTime(),
                "endTime",   request.getEndTime(),
                "reason",    request.getReason()
        );

        sendToAffectedUsers(request.getAffectedUserIds(),
                NotificationType.LOAD_SHEDDING_ALERT,
                "Load Shedding Alert - Mahadiscom",
                params);

        return buildResponse("Load shedding alert sent");
    }

    @Override
    public NotificationResponse transformerFailure(
            TransformerAlertRequest request) {

        Map<String, String> params = Map.of(
                "location",             request.getLocation(),
                "transformerId",        request.getTransformerId(),
                "faultType",            request.getFaultType(),
                "estimatedRestoreTime", nullSafe(request.getEstimatedRestoreTime())
        );

        sendToAffectedUsers(request.getAffectedUserIds(),
                NotificationType.TRANSFORMER_FAILURE,
                "Transformer Failure Alert - Mahadiscom",
                params);

        return buildResponse("Transformer failure alert sent");
    }

    @Override
    public NotificationResponse feederOffAlert(FeederAlertRequest request) {

        Map<String, String> params = Map.of(
                "feederName", request.getFeederName(),
                "areaName",   request.getAreaName(),
                "time",       request.getTime(),
                "reason",     nullSafe(request.getReason())
        );

        sendToAffectedUsers(request.getAffectedUserIds(),
                NotificationType.FEEDER_OFF_ALERT,
                "Feeder Off Alert - Mahadiscom",
                params);

        return buildResponse("Feeder off alert sent");
    }

    @Override
    public NotificationResponse feederOnAlert(FeederAlertRequest request) {

        Map<String, String> params = Map.of(
                "feederName", request.getFeederName(),
                "areaName",   request.getAreaName(),
                "time",       request.getTime(),
                "reason",     nullSafe(request.getReason())
        );

        sendToAffectedUsers(request.getAffectedUserIds(),
                NotificationType.FEEDER_ON_ALERT,
                "Feeder Restored - Mahadiscom",
                params);

        return buildResponse("Feeder on alert sent");
    }

    @Override
    public NotificationResponse voltageFluctuation(
            VoltageAlertRequest request) {

        Map<String, String> params = Map.of(
                "areaName",     request.getAreaName(),
                "voltageLevel", request.getVoltageLevel(),
                "normalRange",  request.getNormalRange(),
                "time",         request.getTime()
        );

        sendToAffectedUsers(request.getAffectedUserIds(),
                NotificationType.VOLTAGE_FLUCTUATION,
                "Voltage Fluctuation Warning - Mahadiscom",
                params);

        return buildResponse("Voltage fluctuation warning sent");
    }

    @Override
    public NotificationResponse areaOverloadAlert(
            PlannedOutageRequest request) {

        Map<String, String> params = Map.of(
                "areaName",  request.getAreaName(),
                "date",      request.getDate(),
                "startTime", request.getStartTime(),
                "endTime",   request.getEndTime(),
                "reason",    request.getReason()
        );

        sendToAffectedUsers(request.getAffectedUserIds(),
                NotificationType.AREA_OVERLOAD_ALERT,
                "Area Overload Alert - Mahadiscom",
                params);

        return buildResponse("Area overload alert sent");
    }

    @Override
    public NotificationResponse emergencyShutdown(
            PlannedOutageRequest request) {

        Map<String, String> params = Map.of(
                "areaName",  request.getAreaName(),
                "date",      request.getDate(),
                "startTime", request.getStartTime(),
                "endTime",   nullSafe(request.getEndTime()),
                "reason",    request.getReason()
        );

        sendToAffectedUsers(request.getAffectedUserIds(),
                NotificationType.EMERGENCY_SHUTDOWN,
                "EMERGENCY Shutdown - Mahadiscom",
                params);

        return buildResponse("Emergency shutdown alert sent");
    }

    // ─── Private Helpers ──────────────────────────────────────────────────

    private void sendToAffectedUsers(List<Long> userIds,
                                     NotificationType type,
                                     String subject,
                                     Map<String, String> params) {

        if (userIds == null || userIds.isEmpty()) {
            log.warn("No affected user IDs for outage type: {}", type);
            return;
        }

        List<User> users = userRepository.findAllByIdIn(userIds);

        log.info("Sending outage alert [{}] to {} users", type, users.size());

        for (User user : users) {
            sendOnChannel(user, ChannelType.WHATSAPP, type, subject, params);
            sendOnChannel(user, ChannelType.EMAIL,    type, subject, params);
        }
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

    private int sizeOf(List<Long> list) {
        return list != null ? list.size() : 0;
    }
}