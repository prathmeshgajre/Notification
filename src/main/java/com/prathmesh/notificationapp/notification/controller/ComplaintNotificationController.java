package com.prathmesh.notificationapp.notification.controller;

import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.dto.complaint.ComplaintRequest;
import com.prathmesh.notificationapp.notification.service.complaint.ComplaintNotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications/complaint")
@RequiredArgsConstructor
public class ComplaintNotificationController {

    private final ComplaintNotificationService complaintNotificationService;

    @PostMapping("/registered")
    public ResponseEntity<NotificationResponse> registered(
            @Valid @RequestBody ComplaintRequest request) {
        return ResponseEntity.ok(
                complaintNotificationService.complaintRegistered(request));
    }

    @PostMapping("/assigned")
    public ResponseEntity<NotificationResponse> assigned(
            @Valid @RequestBody ComplaintRequest request) {
        return ResponseEntity.ok(
                complaintNotificationService.complaintAssigned(request));
    }

    @PostMapping("/officer-started")
    public ResponseEntity<NotificationResponse> officerStarted(
            @Valid @RequestBody ComplaintRequest request) {
        return ResponseEntity.ok(
                complaintNotificationService.officerStartedWork(request));
    }

    @PostMapping("/in-progress")
    public ResponseEntity<NotificationResponse> inProgress(
            @Valid @RequestBody ComplaintRequest request) {
        return ResponseEntity.ok(
                complaintNotificationService.complaintInProgress(request));
    }

    @PostMapping("/resolved")
    public ResponseEntity<NotificationResponse> resolved(
            @Valid @RequestBody ComplaintRequest request) {
        return ResponseEntity.ok(
                complaintNotificationService.complaintResolved(request));
    }

    @PostMapping("/feedback")
    public ResponseEntity<NotificationResponse> feedback(
            @Valid @RequestBody ComplaintRequest request) {
        return ResponseEntity.ok(
                complaintNotificationService.feedbackRequest(request));
    }

    @PostMapping("/escalated")
    public ResponseEntity<NotificationResponse> escalated(
            @Valid @RequestBody ComplaintRequest request) {
        return ResponseEntity.ok(
                complaintNotificationService.complaintEscalated(request));
    }

    @PostMapping("/linked-to-outage")
    public ResponseEntity<NotificationResponse> linkedToOutage(
            @Valid @RequestBody ComplaintRequest request) {
        return ResponseEntity.ok(
                complaintNotificationService.complaintLinkedToOutage(request));
    }

    // Full journey — stage as path variable
    @PostMapping("/journey/{stage}")
    public ResponseEntity<NotificationResponse> journeyUpdate(
            @Valid @RequestBody ComplaintRequest request,
            @PathVariable String stage) {
        return ResponseEntity.ok(
                complaintNotificationService
                        .sendFullJourneyUpdate(request, stage));
    }
}