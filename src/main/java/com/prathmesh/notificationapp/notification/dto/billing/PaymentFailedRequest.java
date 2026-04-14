package com.prathmesh.notificationapp.notification.dto.billing;

import com.prathmesh.notificationapp.notification.dto.BaseNotificationRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class PaymentFailedRequest extends BaseNotificationRequest {

    @NotNull
    private Long userId;

    @NotBlank
    private String connectionId;

    @NotBlank
    private String amount;

    @NotBlank
    private String failureReason;

    @NotBlank
    private String transactionId;

}
