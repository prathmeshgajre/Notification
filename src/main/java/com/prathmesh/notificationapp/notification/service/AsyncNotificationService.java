package com.prathmesh.notificationapp.notification.service;

import com.prathmesh.notificationapp.notification.entity.Notification;

public interface AsyncNotificationService {

    void sendAsync(Notification notification, String subject);
}
