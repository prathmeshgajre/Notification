package com.prathmesh.notificationapp.notification.dto;

import com.prathmesh.notificationapp.notification.enumtype.ChannelType;
import com.prathmesh.notificationapp.notification.enumtype.NotificationPriority;
import lombok.Data;

@Data
public class BaseNotificationRequest {

    // Who is calling this API
    private String callerModule; // "BILLING", "COMPLAINT", "METER" etc.

    // Override channel — if null, system decides based on priority
    private ChannelType channelOverride;

    // Override priority — if null, system uses default for that type
    private NotificationPriority priorityOverride;
}
