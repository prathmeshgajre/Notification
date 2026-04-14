package com.prathmesh.notificationapp.notification.dto.outage;

import com.prathmesh.notificationapp.notification.dto.BaseNotificationRequest;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class TransformerAlertRequest extends BaseNotificationRequest {

    @NotBlank(message = "Location is required")
    private String location;

    @NotBlank(message = "Transformer ID is required")
    private String transformerId;

    @NotBlank(message = "Fault type is required")
    private String faultType;

    private String estimatedRestoreTime;
    private List<Long> affectedUserIds;
}