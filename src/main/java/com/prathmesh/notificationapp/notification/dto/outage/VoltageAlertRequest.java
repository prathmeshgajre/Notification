package com.prathmesh.notificationapp.notification.dto.outage;

import com.prathmesh.notificationapp.notification.dto.BaseNotificationRequest;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class VoltageAlertRequest extends BaseNotificationRequest {

    @NotBlank(message = "Area name is required")
    private String areaName;

    @NotBlank(message = "Voltage level is required")
    private String voltageLevel;

    @NotBlank(message = "Normal range is required")
    private String normalRange;

    @NotBlank(message = "Time is required")
    private String time;

    private List<Long> affectedUserIds;
}