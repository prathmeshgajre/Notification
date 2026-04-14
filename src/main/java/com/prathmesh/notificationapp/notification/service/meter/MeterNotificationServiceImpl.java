package com.prathmesh.notificationapp.notification.service.meter;

import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.dto.meter.*;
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
public class MeterNotificationServiceImpl
        implements MeterNotificationService {

    private final UserRepository           userRepository;
    private final NotificationRepository   notificationRepository;
    private final FileTemplateLoader       fileTemplateLoader;
    private final TemplateEngine           templateEngine;
    private final AsyncNotificationService asyncNotificationService;

    @Override
    public NotificationResponse meterReadingSchedule(
            MeterReadingRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",     user.getName(),
                "connectionId", request.getConnectionId(),
                "date",         request.getDate(),
                "startTime",    nullSafe(request.getStartTime()),
                "endTime",      nullSafe(request.getEndTime())
        );

        sendOnBothChannels(user,
                NotificationType.METER_READING_SCHEDULE,
                "Meter Reading Schedule - Mahadiscom",
                params);

        return buildResponse("Meter reading schedule notification sent");
    }

    @Override
    public NotificationResponse meterReaderAssigned(
            MeterReadingRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",     user.getName(),
                "connectionId", request.getConnectionId(),
                "date",         request.getDate(),
                "readerName",   nullSafe(request.getReaderName()),
                "readerPhone",  nullSafe(request.getReaderPhone()),
                "startTime",    nullSafe(request.getStartTime())
        );

        sendOnBothChannels(user,
                NotificationType.METER_READER_ASSIGNED,
                "Meter Reader Assigned - Mahadiscom",
                params);

        return buildResponse("Meter reader assigned notification sent");
    }

    @Override
    public NotificationResponse meterReadingCompleted(
            MeterReadingRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",         user.getName(),
                "connectionId",     request.getConnectionId(),
                "date",             request.getDate(),
                "previousReading",  nullSafe(request.getPreviousReading()),
                "currentReading",   nullSafe(request.getCurrentReading()),
                "unitsRead",        nullSafe(request.getUnitsRead())
        );

        // Reading completed → email only (detailed)
        sendOnChannel(user,
                ChannelType.EMAIL,
                NotificationType.METER_READING_COMPLETED,
                "Meter Reading Completed - Mahadiscom",
                params);

        return buildResponse("Meter reading completed notification sent");
    }

    @Override
    public NotificationResponse meterReadingFailed(
            MeterReadingRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",       user.getName(),
                "connectionId",   request.getConnectionId(),
                "date",           request.getDate(),
                "failureReason",  nullSafe(request.getFailureReason())
        );

        sendOnBothChannels(user,
                NotificationType.METER_READING_FAILED,
                "Meter Reading Attempt Failed - Mahadiscom",
                params);

        return buildResponse("Meter reading failed notification sent");
    }

    @Override
    public NotificationResponse meterTamperingAlert(
            MeterReadingRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",     user.getName(),
                "connectionId", request.getConnectionId(),
                "meterId",      nullSafe(request.getMeterId()),
                "date",         request.getDate()
        );

        // Tampering is HIGH priority — both channels
        sendOnBothChannels(user,
                NotificationType.METER_TAMPERING_ALERT,
                "ALERT - Meter Tampering Detected - Mahadiscom",
                params);

        return buildResponse("Meter tampering alert sent");
    }

    @Override
    public NotificationResponse smartMeterOffline(
            SmartMeterAlertRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",       user.getName(),
                "connectionId",   request.getConnectionId(),
                "meterId",        request.getMeterId(),
                "lastOnlineTime", nullSafe(request.getLastOnlineTime()),
                "alertTime",      nullSafe(request.getAlertTime())
        );

        sendOnBothChannels(user,
                NotificationType.SMART_METER_OFFLINE,
                "Smart Meter Offline Alert - Mahadiscom",
                params);

        return buildResponse("Smart meter offline alert sent");
    }

    @Override
    public NotificationResponse smartMeterBatteryLow(
            SmartMeterAlertRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",      user.getName(),
                "connectionId",  request.getConnectionId(),
                "meterId",       request.getMeterId(),
                "batteryLevel",  nullSafe(request.getBatteryLevel()),
                "alertTime",     nullSafe(request.getAlertTime())
        );

        // Battery low → WhatsApp only (quick alert)
        sendOnChannel(user,
                ChannelType.WHATSAPP,
                NotificationType.SMART_METER_BATTERY_LOW,
                "Smart Meter Battery Low - Mahadiscom",
                params);

        return buildResponse("Smart meter battery low alert sent");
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