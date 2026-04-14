package com.prathmesh.notificationapp.notification.dto.outage;

import com.prathmesh.notificationapp.notification.dto.BaseNotificationRequest;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class PlannedOutageRequest extends BaseNotificationRequest {

    @NotBlank(message = "Area name is required")
    private String areaName;

    @NotBlank(message = "Date is required")
    private String date;

    @NotBlank(message = "Start time is required")
    private String startTime;

    @NotBlank(message = "End time is required")
    private String endTime;

    @NotBlank(message = "Reason is required")
    private String reason;

    // Admin passes list of affected user IDs
    private List<Long> affectedUserIds;

    private String divisionName;
    private String feederName;
    private String areaCode;
}