package com.prathmesh.notificationapp.notification.service;

import com.prathmesh.notificationapp.notification.dto.BulkNotificationRequest;
import com.prathmesh.notificationapp.notification.dto.BulkNotificationResponse;

public interface BulkNotificationService {

    BulkNotificationResponse sendBulkNotification(BulkNotificationRequest request);
}
