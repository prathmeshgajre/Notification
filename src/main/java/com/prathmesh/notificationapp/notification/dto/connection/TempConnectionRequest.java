package com.prathmesh.notificationapp.notification.dto.connection;

import com.prathmesh.notificationapp.notification.dto.BaseNotificationRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class TempConnectionRequest extends BaseNotificationRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotBlank(message = "Connection ID is required")
    private String connectionId;

    @NotBlank(message = "Expiry date is required")
    private String expiryDate;

    @NotBlank(message = "Days left is required")
    private String daysLeft;

    private String purposeOfConnection;
}