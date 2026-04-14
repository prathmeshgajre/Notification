package com.prathmesh.notificationapp.notification.controller;

import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.dto.safety.SafetyAlertRequest;
import com.prathmesh.notificationapp.notification.service.safety.SafetyNotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications/safety")
@RequiredArgsConstructor
public class SafetyNotificationController {

    private final SafetyNotificationService safetyNotificationService;

    @PostMapping("/electric-pole-danger")
    public ResponseEntity<NotificationResponse> poleDanger(
            @Valid @RequestBody SafetyAlertRequest request) {
        return ResponseEntity.ok(
                safetyNotificationService.electricPoleDanger(request));
    }

    @PostMapping("/fallen-live-wire")
    public ResponseEntity<NotificationResponse> liveWire(
            @Valid @RequestBody SafetyAlertRequest request) {
        return ResponseEntity.ok(
                safetyNotificationService.fallenLiveWire(request));
    }

    @PostMapping("/transformer-leakage")
    public ResponseEntity<NotificationResponse> transformerLeakage(
            @Valid @RequestBody SafetyAlertRequest request) {
        return ResponseEntity.ok(
                safetyNotificationService.transformerLeakage(request));
    }

    @PostMapping("/fire-hazard")
    public ResponseEntity<NotificationResponse> fireHazard(
            @Valid @RequestBody SafetyAlertRequest request) {
        return ResponseEntity.ok(
                safetyNotificationService.fireHazard(request));
    }

    @PostMapping("/weather-advisory")
    public ResponseEntity<NotificationResponse> weatherAdvisory(
            @Valid @RequestBody SafetyAlertRequest request) {
        return ResponseEntity.ok(
                safetyNotificationService.weatherSafetyAdvisory(request));
    }
}