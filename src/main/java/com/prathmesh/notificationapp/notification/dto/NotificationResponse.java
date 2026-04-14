package com.prathmesh.notificationapp.notification.dto;

import com.prathmesh.notificationapp.notification.enumtype.ChannelType;
import com.prathmesh.notificationapp.notification.enumtype.NotificationStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class NotificationResponse {

    private Long              id;
    private String            recipient;
    private ChannelType       channelType;
    private String            message;
    private NotificationStatus status;
    private LocalDateTime     createdAt;
}