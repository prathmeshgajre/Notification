package com.prathmesh.notificationapp.notification.service.account;

import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.dto.account.AccountAlertRequest;

public interface AccountNotificationService {

    NotificationResponse newDeviceLogin(AccountAlertRequest request);
    NotificationResponse kycPending(AccountAlertRequest request);
    NotificationResponse kycExpiring(AccountAlertRequest request);
    NotificationResponse addressProofExpired(AccountAlertRequest request);
    NotificationResponse idProofExpired(AccountAlertRequest request);
}