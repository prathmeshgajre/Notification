package com.prathmesh.notificationapp.notification.controller;

import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.dto.outage.*;
import com.prathmesh.notificationapp.notification.service.outage.OutageNotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications/outage")
@RequiredArgsConstructor
public class OutageNotificationController {

    private final OutageNotificationService outageNotificationService;

    @PostMapping("/planned")
    public ResponseEntity<NotificationResponse> plannedOutage(
            @Valid @RequestBody PlannedOutageRequest request) {
        return ResponseEntity.ok(
                outageNotificationService.plannedOutage(request));
    }

    @PostMapping("/unplanned")
    public ResponseEntity<NotificationResponse> unplannedOutage(
            @Valid @RequestBody PlannedOutageRequest request) {
        return ResponseEntity.ok(
                outageNotificationService.unplannedOutage(request));
    }

    @PostMapping("/restoration")
    public ResponseEntity<NotificationResponse> powerRestoration(
            @Valid @RequestBody PlannedOutageRequest request) {
        return ResponseEntity.ok(
                outageNotificationService.powerRestoration(request));
    }

    @PostMapping("/load-shedding")
    public ResponseEntity<NotificationResponse> loadShedding(
            @Valid @RequestBody PlannedOutageRequest request) {
        return ResponseEntity.ok(
                outageNotificationService.loadSheddingAlert(request));
    }

    @PostMapping("/transformer-failure")
    public ResponseEntity<NotificationResponse> transformerFailure(
            @Valid @RequestBody TransformerAlertRequest request) {
        return ResponseEntity.ok(
                outageNotificationService.transformerFailure(request));
    }

    @PostMapping("/feeder-off")
    public ResponseEntity<NotificationResponse> feederOff(
            @Valid @RequestBody FeederAlertRequest request) {
        return ResponseEntity.ok(
                outageNotificationService.feederOffAlert(request));
    }

    @PostMapping("/feeder-on")
    public ResponseEntity<NotificationResponse> feederOn(
            @Valid @RequestBody FeederAlertRequest request) {
        return ResponseEntity.ok(
                outageNotificationService.feederOnAlert(request));
    }

    @PostMapping("/voltage-fluctuation")
    public ResponseEntity<NotificationResponse> voltageFluctuation(
            @Valid @RequestBody VoltageAlertRequest request) {
        return ResponseEntity.ok(
                outageNotificationService.voltageFluctuation(request));
    }

    @PostMapping("/area-overload")
    public ResponseEntity<NotificationResponse> areaOverload(
            @Valid @RequestBody PlannedOutageRequest request) {
        return ResponseEntity.ok(
                outageNotificationService.areaOverloadAlert(request));
    }

    @PostMapping("/emergency-shutdown")
    public ResponseEntity<NotificationResponse> emergencyShutdown(
            @Valid @RequestBody PlannedOutageRequest request) {
        return ResponseEntity.ok(
                outageNotificationService.emergencyShutdown(request));
    }
}