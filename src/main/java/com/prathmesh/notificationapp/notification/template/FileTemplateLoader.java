package com.prathmesh.notificationapp.notification.template;

import com.prathmesh.notificationapp.notification.enumtype.ChannelType;
import com.prathmesh.notificationapp.notification.enumtype.NotificationType;
import com.prathmesh.notificationapp.notification.exception.TemplateNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
@Slf4j
public class FileTemplateLoader {

    private final Map<String, String> templateCache = new ConcurrentHashMap<>();

    // ✅ Maps each NotificationType to its category subfolder
    private static final Map<NotificationType, String> CATEGORY_MAP = Map.ofEntries(
            // Billing
            Map.entry(NotificationType.BILL_GENERATED,           "billing"),
            Map.entry(NotificationType.HIGH_BILL_ALERT,          "billing"),
            Map.entry(NotificationType.LOW_BILL_ALERT,           "billing"),
            Map.entry(NotificationType.BILL_DUE_REMINDER,        "billing"),
            Map.entry(NotificationType.BILL_OVERDUE,             "billing"),
            Map.entry(NotificationType.PAYMENT_SUCCESSFUL,       "billing"),
            Map.entry(NotificationType.PAYMENT_FAILED,           "billing"),
            Map.entry(NotificationType.AUTO_PAY_FAILED,          "billing"),
            Map.entry(NotificationType.BILL_CORRECTION_ISSUED,   "billing"),
            Map.entry(NotificationType.DELAYED_BILL_DELIVERY,    "billing"),
            Map.entry(NotificationType.BILL_RECEIPT,             "billing"),
            Map.entry(NotificationType.LATE_PAYMENT_PENALTY,     "billing"),

            // Connection
            Map.entry(NotificationType.DISCONNECTION_WARNING,         "connection"),
            Map.entry(NotificationType.POWER_DISCONNECTED,            "connection"),
            Map.entry(NotificationType.POWER_RECONNECTED,             "connection"),
            Map.entry(NotificationType.NEW_CONNECTION_APPROVED,       "connection"),
            Map.entry(NotificationType.NEW_CONNECTION_DOC_MISSING,    "connection"),
            Map.entry(NotificationType.NEW_CONNECTION_REJECTED,       "connection"),
            Map.entry(NotificationType.CONNECTION_PERMANENTLY_CLOSED, "connection"),
            Map.entry(NotificationType.TEMP_CONNECTION_EXPIRY_REMINDER, "connection"),
            Map.entry(NotificationType.MULTI_CONNECTION_BILL,         "connection"),
            Map.entry(NotificationType.CONNECTION_CLOSED_OTHERS_ACTIVE,"connection"),
            Map.entry(NotificationType.CONNECTION_WISE_UPDATE,        "connection"),

            // Outage
            Map.entry(NotificationType.PLANNED_OUTAGE,       "outage"),
            Map.entry(NotificationType.UNPLANNED_OUTAGE,     "outage"),
            Map.entry(NotificationType.POWER_RESTORATION,    "outage"),
            Map.entry(NotificationType.LOAD_SHEDDING_ALERT,  "outage"),
            Map.entry(NotificationType.TRANSFORMER_FAILURE,  "outage"),
            Map.entry(NotificationType.FEEDER_OFF_ALERT,     "outage"),
            Map.entry(NotificationType.FEEDER_ON_ALERT,      "outage"),
            Map.entry(NotificationType.VOLTAGE_FLUCTUATION,  "outage"),
            Map.entry(NotificationType.AREA_OVERLOAD_ALERT,  "outage"),
            Map.entry(NotificationType.EMERGENCY_SHUTDOWN,   "outage"),
            Map.entry(NotificationType.AREA_WIDE_OUTAGE,     "outage"),
            Map.entry(NotificationType.ZONE_SPECIFIC_ALERT,  "outage"),
            Map.entry(NotificationType.SOCIETY_LEVEL_NOTICE, "outage"),
            Map.entry(NotificationType.WARD_MAINTENANCE_NOTICE, "outage"),
            Map.entry(NotificationType.REGION_DISASTER_ALERT,  "outage"),

            // Meter
            Map.entry(NotificationType.METER_READING_SCHEDULE,  "meter"),
            Map.entry(NotificationType.METER_READER_ASSIGNED,   "meter"),
            Map.entry(NotificationType.METER_READING_COMPLETED, "meter"),
            Map.entry(NotificationType.METER_READING_FAILED,    "meter"),
            Map.entry(NotificationType.METER_TAMPERING_ALERT,   "meter"),
            Map.entry(NotificationType.SMART_METER_OFFLINE,     "meter"),
            Map.entry(NotificationType.SMART_METER_BATTERY_LOW, "meter"),

            // Complaint
            Map.entry(NotificationType.COMPLAINT_REGISTERED,       "complaint"),
            Map.entry(NotificationType.COMPLAINT_ASSIGNED,         "complaint"),
            Map.entry(NotificationType.COMPLAINT_OFFICER_STARTED,  "complaint"),
            Map.entry(NotificationType.COMPLAINT_IN_PROGRESS,      "complaint"),
            Map.entry(NotificationType.COMPLAINT_RESOLVED,         "complaint"),
            Map.entry(NotificationType.COMPLAINT_FEEDBACK,         "complaint"),
            Map.entry(NotificationType.COMPLAINT_ESCALATED,        "complaint"),
            Map.entry(NotificationType.COMPLAINT_LINKED_TO_OUTAGE, "complaint"),

            // Safety
            Map.entry(NotificationType.ELECTRIC_POLE_DANGER,    "safety"),
            Map.entry(NotificationType.FALLEN_LIVE_WIRE,         "safety"),
            Map.entry(NotificationType.TRANSFORMER_LEAKAGE,      "safety"),
            Map.entry(NotificationType.FIRE_SHORT_CIRCUIT,       "safety"),
            Map.entry(NotificationType.WEATHER_SAFETY_ADVISORY,  "safety"),

            // Account
            Map.entry(NotificationType.NEW_DEVICE_LOGIN,       "account"),
            Map.entry(NotificationType.KYC_PENDING,            "account"),
            Map.entry(NotificationType.KYC_EXPIRING,           "account"),
            Map.entry(NotificationType.ADDRESS_PROOF_EXPIRED,  "account"),
            Map.entry(NotificationType.ID_PROOF_EXPIRED,       "account"),

            // Legacy
            Map.entry(NotificationType.USER_REGISTRATION,  "account"),
            Map.entry(NotificationType.OTP_VERIFICATION,   "account"),
            Map.entry(NotificationType.MAINTENANCE_NOTICE, "outage"),
            Map.entry(NotificationType.SERVICE_DISCONNECTED,  "connection"),
            Map.entry(NotificationType.SERVICE_RECONNECTED,   "connection")
    );

    public String load(NotificationType templateName, ChannelType channel) {

        String cacheKey = templateName.name() + "_" + channel.name();

        return templateCache.computeIfAbsent(cacheKey, key -> {

            String folder    = channel == ChannelType.EMAIL ? "email" : "whatsapp";
            String extension = channel == ChannelType.EMAIL ? ".html" : ".txt";
            String category  = CATEGORY_MAP.getOrDefault(
                    templateName, "general");

            // Path: templates/email/billing/BILL_GENERATED.html
            String path = "templates/" + folder + "/" + category
                    + "/" + templateName.name() + extension;

            try {
                ClassPathResource resource = new ClassPathResource(path);
                byte[] bytes = resource.getInputStream().readAllBytes();
                log.info("✅ Template loaded: {}", path);
                return new String(bytes, StandardCharsets.UTF_8);

            } catch (IOException e) {
                log.error("❌ Template not found: {}", path);
                throw new TemplateNotFoundException(
                        templateName.name(), channel.name());
            }
        });
    }

    public void clearCache() {
        templateCache.clear();
        log.info("🔄 Template cache cleared");
    }
}