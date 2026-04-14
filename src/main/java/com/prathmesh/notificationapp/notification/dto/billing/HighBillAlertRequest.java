package com.prathmesh.notificationapp.notification.dto.billing;

import com.prathmesh.notificationapp.notification.dto.BaseNotificationRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class HighBillAlertRequest extends BaseNotificationRequest {

    @NotNull
    private Long userId;

    @NotBlank
    private String connectionId;

    @NotBlank
    private String currentAmount;

    @NotBlank
    private String previousAmount;

    @NotBlank
    private String increasePercent; // "45%"

    @NotBlank
    private String billingMonth;
}
