package com.prathmesh.notificationapp.notification.controller;

import com.prathmesh.notificationapp.notification.dto.BulkNotificationRequest;
import com.prathmesh.notificationapp.notification.dto.BulkNotificationResponse;
import com.prathmesh.notificationapp.notification.dto.NotificationRequest;
import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.service.BulkNotificationService;
import com.prathmesh.notificationapp.notification.service.NotificationService;
import com.prathmesh.notificationapp.notification.template.FileTemplateLoader;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService     notificationService;
    private final BulkNotificationService bulkNotificationService;
    private final FileTemplateLoader      fileTemplateLoader; // ✅ ADDED

    @PostMapping("/send")
    public ResponseEntity<NotificationResponse> send(
            @Valid @RequestBody NotificationRequest request) {
        return ResponseEntity.ok(notificationService.sendNotification(request));
    }

    @PostMapping("/bulk")
    public ResponseEntity<BulkNotificationResponse> sendBulk(
            @Valid @RequestBody BulkNotificationRequest request) {
        return ResponseEntity.ok(
                bulkNotificationService.sendBulkNotification(request));
    }

    @PostMapping("/admin/templates/reload")
    public ResponseEntity<String> reloadTemplates() {
        fileTemplateLoader.clearCache();
        return ResponseEntity.ok("Template cache cleared successfully.");
    }
}