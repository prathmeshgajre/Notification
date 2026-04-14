package com.prathmesh.notificationapp.notification.service.outage;

import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.dto.outage.*;

public interface OutageNotificationService {

    NotificationResponse plannedOutage(PlannedOutageRequest request);
    NotificationResponse unplannedOutage(PlannedOutageRequest request);
    NotificationResponse powerRestoration(PlannedOutageRequest request);
    NotificationResponse loadSheddingAlert(PlannedOutageRequest request);
    NotificationResponse transformerFailure(TransformerAlertRequest request);
    NotificationResponse feederOffAlert(FeederAlertRequest request);
    NotificationResponse feederOnAlert(FeederAlertRequest request);
    NotificationResponse voltageFluctuation(VoltageAlertRequest request);
    NotificationResponse areaOverloadAlert(PlannedOutageRequest request);
    NotificationResponse emergencyShutdown(PlannedOutageRequest request);
}