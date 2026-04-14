package com.prathmesh.notificationapp.notification.dto.outage;

import com.prathmesh.notificationapp.notification.dto.BaseNotificationRequest;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class FeederAlertRequest extends BaseNotificationRequest {

    @NotBlank(message = "Feeder name is required")
    private String feederName;

    @NotBlank(message = "Area name is required")
    private String areaName;

    @NotBlank(message = "Time is required")
    private String time;

    private String reason;
    private List<Long> affectedUserIds;
}