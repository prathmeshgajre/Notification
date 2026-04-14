package com.prathmesh.notificationapp.notification.controller;

import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.dto.meter.*;
import com.prathmesh.notificationapp.notification.service.meter.MeterNotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications/meter")
@RequiredArgsConstructor
public class MeterNotificationController {

    private final MeterNotificationService meterNotificationService;

    @PostMapping("/reading-schedule")
    public ResponseEntity<NotificationResponse> readingSchedule(
            @Valid @RequestBody MeterReadingRequest request) {
        return ResponseEntity.ok(
                meterNotificationService.meterReadingSchedule(request));
    }

    @PostMapping("/reader-assigned")
    public ResponseEntity<NotificationResponse> readerAssigned(
            @Valid @RequestBody MeterReadingRequest request) {
        return ResponseEntity.ok(
                meterNotificationService.meterReaderAssigned(request));
    }

    @PostMapping("/reading-completed")
    public ResponseEntity<NotificationResponse> readingCompleted(
            @Valid @RequestBody MeterReadingRequest request) {
        return ResponseEntity.ok(
                meterNotificationService.meterReadingCompleted(request));
    }

    @PostMapping("/reading-failed")
    public ResponseEntity<NotificationResponse> readingFailed(
            @Valid @RequestBody MeterReadingRequest request) {
        return ResponseEntity.ok(
                meterNotificationService.meterReadingFailed(request));
    }

    @PostMapping("/tampering-alert")
    public ResponseEntity<NotificationResponse> tamperingAlert(
            @Valid @RequestBody MeterReadingRequest request) {
        return ResponseEntity.ok(
                meterNotificationService.meterTamperingAlert(request));
    }

    @PostMapping("/smart-offline")
    public ResponseEntity<NotificationResponse> smartOffline(
            @Valid @RequestBody SmartMeterAlertRequest request) {
        return ResponseEntity.ok(
                meterNotificationService.smartMeterOffline(request));
    }

    @PostMapping("/smart-battery-low")
    public ResponseEntity<NotificationResponse> smartBatteryLow(
            @Valid @RequestBody SmartMeterAlertRequest request) {
        return ResponseEntity.ok(
                meterNotificationService.smartMeterBatteryLow(request));
    }
}