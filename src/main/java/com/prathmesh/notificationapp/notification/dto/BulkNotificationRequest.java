package com.prathmesh.notificationapp.notification.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class BulkNotificationRequest {

    @NotEmpty(message = "User IDs cannot be empty")
    private List<Long> userIds;

    @NotBlank(message = "Message cannot be empty")
    private String message;

    @NotBlank(message = "Subject cannot be empty")
    private String subject;


    private LocalDateTime scheduledAt;
}
