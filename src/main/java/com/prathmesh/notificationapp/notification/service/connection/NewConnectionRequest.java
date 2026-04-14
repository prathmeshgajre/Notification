package com.prathmesh.notificationapp.notification.service.connection;

import com.prathmesh.notificationapp.notification.dto.BaseNotificationRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class NewConnectionRequest extends BaseNotificationRequest {

    @NotNull
    private Long userId;

    @NotBlank
    private String applicationNumber;

    @NotBlank
    private String consumerName;

    private String missingDocuments; // used for DOC_MISSING type
    private String rejectionReason;  // used for REJECTED type
    private String connectionId;     // set when approved
    private String approvalDate;
}
