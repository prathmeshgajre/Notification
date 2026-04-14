package com.prathmesh.notificationapp.notification.dto.connection;

import com.prathmesh.notificationapp.notification.dto.BaseNotificationRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class NewConnectionRequest extends BaseNotificationRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotBlank(message = "Application number is required")
    private String applicationNumber;

    @NotBlank(message = "Consumer name is required")
    private String consumerName;

    private String connectionId;       // set when approved
    private String approvalDate;       // set when approved
    private String missingDocuments;   // set when doc missing
    private String rejectionReason;    // set when rejected
}