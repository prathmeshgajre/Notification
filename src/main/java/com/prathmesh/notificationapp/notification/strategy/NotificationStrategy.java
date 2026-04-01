package com.prathmesh.notificationapp.notification.strategy;

import com.prathmesh.notificationapp.notification.entity.Notification;
import com.prathmesh.notificationapp.notification.enumtype.ChannelType;

public interface NotificationStrategy {

    void send(Notification notification);
        ChannelType getChannelType();

}
