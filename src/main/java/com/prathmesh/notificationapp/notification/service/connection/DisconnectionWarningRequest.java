package com.prathmesh.notificationapp.notification.service.connection;

import com.prathmesh.notificationapp.notification.dto.BaseNotificationRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class DisconnectionWarningRequest extends BaseNotificationRequest {

    @NotNull
    private Long userId;

    @NotBlank
    private String connectionId;

    @NotBlank
    private String outstandingAmount;

    @NotBlank
    private String disconnectionDate; // when disconnection will happen

    private String consumerNumber;

}
