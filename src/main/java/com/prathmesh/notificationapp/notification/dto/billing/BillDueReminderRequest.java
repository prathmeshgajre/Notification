package com.prathmesh.notificationapp.notification.dto.billing;

import com.prathmesh.notificationapp.notification.dto.BaseNotificationRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class BillDueReminderRequest extends BaseNotificationRequest {

    @NotNull
    private Long userId;

    @NotBlank
    private String connectionId;

    @NotBlank
    private String amount;

    @NotBlank
    private String dueDate;

    @NotBlank
    private String daysLeft; // "3 days", "1 day", "Today"
}
