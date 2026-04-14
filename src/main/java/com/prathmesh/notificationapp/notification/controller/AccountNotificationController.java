package com.prathmesh.notificationapp.notification.controller;

import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.dto.account.AccountAlertRequest;
import com.prathmesh.notificationapp.notification.service.account.AccountNotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications/account")
@RequiredArgsConstructor
public class AccountNotificationController {

    private final AccountNotificationService accountNotificationService;

    @PostMapping("/new-device-login")
    public ResponseEntity<NotificationResponse> newDeviceLogin(
            @Valid @RequestBody AccountAlertRequest request) {
        return ResponseEntity.ok(
                accountNotificationService.newDeviceLogin(request));
    }

    @PostMapping("/kyc-pending")
    public ResponseEntity<NotificationResponse> kycPending(
            @Valid @RequestBody AccountAlertRequest request) {
        return ResponseEntity.ok(
                accountNotificationService.kycPending(request));
    }

    @PostMapping("/kyc-expiring")
    public ResponseEntity<NotificationResponse> kycExpiring(
            @Valid @RequestBody AccountAlertRequest request) {
        return ResponseEntity.ok(
                accountNotificationService.kycExpiring(request));
    }

    @PostMapping("/address-expired")
    public ResponseEntity<NotificationResponse> addressExpired(
            @Valid @RequestBody AccountAlertRequest request) {
        return ResponseEntity.ok(
                accountNotificationService.addressProofExpired(request));
    }

    @PostMapping("/id-expired")
    public ResponseEntity<NotificationResponse> idExpired(
            @Valid @RequestBody AccountAlertRequest request) {
        return ResponseEntity.ok(
                accountNotificationService.idProofExpired(request));
    }
}