package com.prathmesh.notificationapp.notification.dto.complaint;

import com.prathmesh.notificationapp.notification.dto.BaseNotificationRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ComplaintRequest extends BaseNotificationRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotBlank(message = "Complaint ID is required")
    private String complaintId;

    @NotBlank(message = "Complaint type is required")
    private String complaintType;

    private String connectionId;
    private String officerName;
    private String officerPhone;
    private String estimatedTime;
    private String resolvedDate;
    private String feedbackLink;
    private String escalationReason;
    private Long   officerUserId;   // to notify officer too
}