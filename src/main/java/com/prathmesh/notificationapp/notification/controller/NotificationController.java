package com.prathmesh.notificationapp.notification.controller;

import com.prathmesh.notificationapp.notification.dto.BulkNotificationRequest;
import com.prathmesh.notificationapp.notification.dto.BulkNotificationResponse;
import com.prathmesh.notificationapp.notification.dto.NotificationRequest;
import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.service.BulkNotificationService;
import com.prathmesh.notificationapp.notification.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;
    private final BulkNotificationService bulkNotificationService;

    @PostMapping
    public ResponseEntity<NotificationResponse> sendNotification(@Valid @RequestBody NotificationRequest request) {
        NotificationResponse response = notificationService.sendNotification(request);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/bulk")
    public ResponseEntity<BulkNotificationResponse> sendBulkNotification(@Valid @RequestBody BulkNotificationRequest request){
        return ResponseEntity.ok(bulkNotificationService.sendBulkNotification(request));
    }

}