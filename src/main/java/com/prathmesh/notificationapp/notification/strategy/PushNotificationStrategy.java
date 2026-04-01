package com.prathmesh.notificationapp.notification.strategy;

import com.prathmesh.notificationapp.notification.entity.Notification;
import com.prathmesh.notificationapp.notification.enumtype.ChannelType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class PushNotificationStrategy implements NotificationStrategy{

    @Override
    public void send(Notification notification) {
        log.info("Sending PUSH notification to: {}", notification.getRecipient());
        log.info("Message: {}", notification.getMessage());
    }

    @Override
    public ChannelType getChannelType() {
        return ChannelType.PUSH;
    }
}
