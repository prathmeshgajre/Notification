package com.prathmesh.notificationapp.notification.service;

import com.prathmesh.notificationapp.notification.dto.NotificationRequest;
import com.prathmesh.notificationapp.notification.dto.NotificationResponse;

public interface NotificationService {

    NotificationResponse sendNotification(NotificationRequest request);
}
