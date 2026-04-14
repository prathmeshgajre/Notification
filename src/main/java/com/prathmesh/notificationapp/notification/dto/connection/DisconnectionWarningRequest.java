package com.prathmesh.notificationapp.notification.dto.connection;

import com.prathmesh.notificationapp.notification.dto.BaseNotificationRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class DisconnectionWarningRequest extends BaseNotificationRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotBlank(message = "Connection ID is required")
    private String connectionId;

    @NotBlank(message = "Outstanding amount is required")
    private String outstandingAmount;

    @NotBlank(message = "Disconnection date is required")
    private String disconnectionDate;

    private String consumerNumber;
}