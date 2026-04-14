package com.prathmesh.notificationapp.notification.dto.account;

import com.prathmesh.notificationapp.notification.dto.BaseNotificationRequest;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class AccountAlertRequest extends BaseNotificationRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    private String deviceInfo;       // new device login
    private String loginTime;        // new device login
    private String loginLocation;    // new device login

    private String kycExpiryDate;    // KYC expiring
    private String daysLeft;         // KYC expiring / doc expiry

    private String documentType;     // Address/ID proof expired
    private String expiryDate;       // document expiry date

    private String connectionId;     // which connection KYC pending
}