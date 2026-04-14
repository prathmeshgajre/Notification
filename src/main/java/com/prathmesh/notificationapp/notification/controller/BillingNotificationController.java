package com.prathmesh.notificationapp.notification.controller;

import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.dto.billing.*;
import com.prathmesh.notificationapp.notification.service.billing.BillingNotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications/billing")
@RequiredArgsConstructor
public class BillingNotificationController {

    private final BillingNotificationService billingNotificationService;

    @PostMapping("/bill-generated")
    public ResponseEntity<NotificationResponse> billGenerated(
            @Valid @RequestBody BillGeneratedRequest request) {
        return ResponseEntity.ok(
                billingNotificationService.billGenerated(request));
    }

    @PostMapping("/high-bill-alert")
    public ResponseEntity<NotificationResponse> highBillAlert(
            @Valid @RequestBody HighBillAlertRequest request) {
        return ResponseEntity.ok(
                billingNotificationService.highBillAlert(request));
    }

    @PostMapping("/low-bill-alert")
    public ResponseEntity<NotificationResponse> lowBillAlert(
            @Valid @RequestBody HighBillAlertRequest request) {
        return ResponseEntity.ok(
                billingNotificationService.lowBillAlert(request));
    }

    @PostMapping("/due-reminder")
    public ResponseEntity<NotificationResponse> dueReminder(
            @Valid @RequestBody BillDueReminderRequest request) {
        return ResponseEntity.ok(
                billingNotificationService.billDueReminder(request));
    }

    @PostMapping("/overdue")
    public ResponseEntity<NotificationResponse> overdue(
            @Valid @RequestBody BillDueReminderRequest request) {
        return ResponseEntity.ok(
                billingNotificationService.billOverdue(request));
    }

    @PostMapping("/payment-success")
    public ResponseEntity<NotificationResponse> paymentSuccess(
            @Valid @RequestBody PaymentSuccessRequest request) {
        return ResponseEntity.ok(
                billingNotificationService.paymentSuccessful(request));
    }

    @PostMapping("/payment-failed")
    public ResponseEntity<NotificationResponse> paymentFailed(
            @Valid @RequestBody PaymentFailedRequest request) {
        return ResponseEntity.ok(
                billingNotificationService.paymentFailed(request));
    }

    @PostMapping("/auto-pay-failed")
    public ResponseEntity<NotificationResponse> autoPayFailed(
            @Valid @RequestBody PaymentFailedRequest request) {
        return ResponseEntity.ok(
                billingNotificationService.autoPayFailed(request));
    }

    @PostMapping("/bill-correction")
    public ResponseEntity<NotificationResponse> billCorrection(
            @Valid @RequestBody BillGeneratedRequest request) {
        return ResponseEntity.ok(
                billingNotificationService.billCorrectionIssued(request));
    }

    @PostMapping("/delayed-bill")
    public ResponseEntity<NotificationResponse> delayedBill(
            @Valid @RequestBody BillGeneratedRequest request) {
        return ResponseEntity.ok(
                billingNotificationService.delayedBillDelivery(request));
    }
}
