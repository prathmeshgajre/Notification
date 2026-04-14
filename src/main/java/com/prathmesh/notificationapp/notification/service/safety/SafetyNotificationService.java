package com.prathmesh.notificationapp.notification.service.safety;

import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.dto.safety.SafetyAlertRequest;

public interface SafetyNotificationService {

    NotificationResponse electricPoleDanger(SafetyAlertRequest request);
    NotificationResponse fallenLiveWire(SafetyAlertRequest request);
    NotificationResponse transformerLeakage(SafetyAlertRequest request);
    NotificationResponse fireHazard(SafetyAlertRequest request);
    NotificationResponse weatherSafetyAdvisory(SafetyAlertRequest request);
}