package com.prathmesh.notificationapp.notification.service.connection;

import com.prathmesh.notificationapp.notification.dto.BaseNotificationRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class TempConnectionRequest extends BaseNotificationRequest {

    @NotNull
    private Long userId;

    @NotBlank
    private String connectionId;

    @NotBlank
    private String expiryDate;

    @NotBlank
    private String daysLeft;

    private String purposeOfConnection;
}
