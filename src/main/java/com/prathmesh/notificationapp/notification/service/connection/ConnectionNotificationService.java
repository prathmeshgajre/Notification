package com.prathmesh.notificationapp.notification.service.connection;

import com.prathmesh.notificationapp.notification.dto.NotificationResponse;

public interface ConnectionNotificationService {

    NotificationResponse disconnectionWarning(DisconnectionWarningRequest request);
    NotificationResponse powerDisconnected(DisconnectionWarningRequest request);
    NotificationResponse powerReconnected(DisconnectionWarningRequest request);
    NotificationResponse newConnectionApproved(NewConnectionRequest request);
    NotificationResponse newConnectionDocMissing(NewConnectionRequest request);
    NotificationResponse newConnectionRejected(NewConnectionRequest request);
    NotificationResponse connectionPermanentlyClosed(DisconnectionWarningRequest request);
    NotificationResponse tempConnectionExpiryReminder(TempConnectionRequest request);

}
