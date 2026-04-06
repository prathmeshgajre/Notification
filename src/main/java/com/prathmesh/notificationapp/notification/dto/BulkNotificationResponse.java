package com.prathmesh.notificationapp.notification.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BulkNotificationResponse {

    private int totalUsers;
    private int successCount;
    private int failedCount;
    private String status;
    private String scheduledAt;

}