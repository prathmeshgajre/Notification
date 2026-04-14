package com.prathmesh.notificationapp.notification.dto.safety;

import com.prathmesh.notificationapp.notification.dto.BaseNotificationRequest;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class SafetyAlertRequest extends BaseNotificationRequest {

    @NotBlank
    private String location;

    @NotBlank
    private String description;

    @NotBlank
    private String reportedBy;

    private String nearestLandmark;
    private String helplineNumber;
    private java.util.List<Long> affectedUserIds; // nearby users to alert
    private String areaCode;
}
