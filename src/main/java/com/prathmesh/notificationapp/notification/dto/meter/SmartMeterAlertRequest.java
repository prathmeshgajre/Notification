package com.prathmesh.notificationapp.notification.dto.meter;

import com.prathmesh.notificationapp.notification.dto.BaseNotificationRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class SmartMeterAlertRequest extends BaseNotificationRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotBlank(message = "Connection ID is required")
    private String connectionId;

    @NotBlank(message = "Meter ID is required")
    private String meterId;

    private String batteryLevel;     // used for battery low
    private String lastOnlineTime;   // used for offline alert
    private String alertTime;
}