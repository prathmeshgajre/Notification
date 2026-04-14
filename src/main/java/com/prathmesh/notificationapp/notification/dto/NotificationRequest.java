package com.prathmesh.notificationapp.notification.dto;

import com.prathmesh.notificationapp.notification.enumtype.ChannelType;
import com.prathmesh.notificationapp.notification.enumtype.NotificationStatus;
import com.prathmesh.notificationapp.notification.enumtype.NotificationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Map;

@Data
public class NotificationRequest {

    @NotBlank(message = "Recipient is required")
    private String recipient;

    @NotNull(message = "Channel type is required")
    private ChannelType channelType;

    @NotBlank(message = "Message cannot be empty")
    private String message;

    @NotNull(message = "Template name is required")
    private NotificationType templateName;

    @NotNull(message = "Data map is required")
    private Map<String, String> data;
}
