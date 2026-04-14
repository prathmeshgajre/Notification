package com.prathmesh.notificationapp.notification.dto.billing;

import com.prathmesh.notificationapp.notification.dto.BaseNotificationRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class BillGeneratedRequest extends BaseNotificationRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotBlank(message = "Connection ID is required")
    private String connectionId;

    @NotBlank(message = "Billing month is required")
    private String billingMonth;

    @NotBlank(message = "Amount is required")
    private String amount;

    @NotBlank(message = "Units consumed is required")
    private String unitsConsumed;

    @NotBlank(message = "Due date is required")
    private String dueDate;

    @NotBlank(message = "Consumer number is required")
    private String consumerNumber;



}
