package com.prathmesh.notificationapp.notification.dto;

import com.prathmesh.notificationapp.notification.enumtype.ChannelType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class NotificationRequest {

    @NotBlank(message = "Recipient is required")
    private String recipient;

    @NotNull(message = "Channel type is required")
    private ChannelType channelType;

    @NotBlank(message = "Message cannot be empty")
    private String message;
}
