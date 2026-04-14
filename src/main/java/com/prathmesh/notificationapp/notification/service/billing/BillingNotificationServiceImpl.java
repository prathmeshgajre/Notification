package com.prathmesh.notificationapp.notification.service.billing;

import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.dto.billing.*;
import com.prathmesh.notificationapp.notification.entity.Notification;
import com.prathmesh.notificationapp.notification.enumtype.*;
import com.prathmesh.notificationapp.notification.repository.NotificationRepository;
import com.prathmesh.notificationapp.notification.service.AsyncNotificationService;
import com.prathmesh.notificationapp.notification.template.FileTemplateLoader;
import com.prathmesh.notificationapp.notification.template.TemplateEngine;
import com.prathmesh.notificationapp.notification.entity.User;
import com.prathmesh.notificationapp.notification.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class BillingNotificationServiceImpl implements BillingNotificationService {

    private final UserRepository            userRepository;
    private final NotificationRepository    notificationRepository;
    private final FileTemplateLoader        fileTemplateLoader;
    private final TemplateEngine            templateEngine;
    private final AsyncNotificationService  asyncNotificationService;

    @Override
    public NotificationResponse billGenerated(BillGeneratedRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",       user.getName(),
                "connectionId",   request.getConnectionId(),
                "consumerNumber", request.getConsumerNumber(),
                "billingMonth",   request.getBillingMonth(),
                "amount",         request.getAmount(),
                "unitsConsumed",  request.getUnitsConsumed(),
                "dueDate",        request.getDueDate()
        );

        sendOnBothChannels(user, NotificationType.BILL_GENERATED,
                "Electricity Bill Generated - Mahadiscom", params);

        return buildResponse("Bill Generated notification queued for user: "
                + user.getId());
    }

    @Override
    public NotificationResponse paymentSuccessful(PaymentSuccessRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",       user.getName(),
                "connectionId",   request.getConnectionId(),
                "consumerNumber", request.getConsumerNumber(),
                "amount",         request.getAmount(),
                "transactionId",  request.getTransactionId(),
                "paymentDate",    request.getPaymentDate()
        );

        sendOnBothChannels(user, NotificationType.PAYMENT_SUCCESSFUL,
                "Payment Confirmed - Mahadiscom", params);

        return buildResponse("Payment success notification queued");
    }

    @Override
    public NotificationResponse paymentFailed(PaymentFailedRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",       user.getName(),
                "connectionId",   request.getConnectionId(),
                "amount",         request.getAmount(),
                "transactionId",  request.getTransactionId(),
                "failureReason",  request.getFailureReason()
        );

        sendOnBothChannels(user, NotificationType.PAYMENT_FAILED,
                "Payment Failed - Mahadiscom", params);

        return buildResponse("Payment failed notification queued");
    }

    @Override
    public NotificationResponse highBillAlert(HighBillAlertRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",         user.getName(),
                "connectionId",     request.getConnectionId(),
                "currentAmount",    request.getCurrentAmount(),
                "previousAmount",   request.getPreviousAmount(),
                "increasePercent",  request.getIncreasePercent(),
                "billingMonth",     request.getBillingMonth()
        );

        sendOnBothChannels(user, NotificationType.HIGH_BILL_ALERT,
                "High Bill Alert - Mahadiscom", params);

        return buildResponse("High bill alert queued");
    }

    @Override
    public NotificationResponse lowBillAlert(HighBillAlertRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",         user.getName(),
                "connectionId",     request.getConnectionId(),
                "currentAmount",    request.getCurrentAmount(),
                "previousAmount",   request.getPreviousAmount(),
                "increasePercent",  request.getIncreasePercent(),
                "billingMonth",     request.getBillingMonth()
        );

        sendOnChannel(user, ChannelType.EMAIL,
                NotificationType.LOW_BILL_ALERT,
                "Low Bill Alert - Mahadiscom", params);

        return buildResponse("Low bill alert queued");
    }

    @Override
    public NotificationResponse billDueReminder(BillDueReminderRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",      user.getName(),
                "connectionId",  request.getConnectionId(),
                "amount",        request.getAmount(),
                "dueDate",       request.getDueDate(),
                "daysLeft",      request.getDaysLeft()
        );

        sendOnBothChannels(user, NotificationType.BILL_DUE_REMINDER,
                "Bill Due Reminder - Mahadiscom", params);

        return buildResponse("Bill due reminder queued");
    }

    @Override
    public NotificationResponse billOverdue(BillDueReminderRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",     user.getName(),
                "connectionId", request.getConnectionId(),
                "amount",       request.getAmount(),
                "dueDate",      request.getDueDate(),
                "daysLeft",     request.getDaysLeft()
        );

        sendOnBothChannels(user, NotificationType.BILL_OVERDUE,
                "Bill Overdue - Mahadiscom", params);

        return buildResponse("Bill overdue notification queued");
    }

    @Override
    public NotificationResponse autoPayFailed(PaymentFailedRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",      user.getName(),
                "connectionId",  request.getConnectionId(),
                "amount",        request.getAmount(),
                "failureReason", request.getFailureReason()
        );

        sendOnBothChannels(user, NotificationType.AUTO_PAY_FAILED,
                "Auto-Pay Failed - Mahadiscom", params);

        return buildResponse("Auto-pay failed notification queued");
    }

    @Override
    public NotificationResponse billCorrectionIssued(BillGeneratedRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",       user.getName(),
                "connectionId",   request.getConnectionId(),
                "billingMonth",   request.getBillingMonth(),
                "amount",         request.getAmount(),
                "consumerNumber", request.getConsumerNumber()
        );

        sendOnBothChannels(user, NotificationType.BILL_CORRECTION_ISSUED,
                "Bill Correction Issued - Mahadiscom", params);

        return buildResponse("Bill correction notification queued");
    }

    @Override
    public NotificationResponse delayedBillDelivery(BillGeneratedRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",      user.getName(),
                "connectionId",  request.getConnectionId(),
                "billingMonth",  request.getBillingMonth()
        );

        sendOnChannel(user, ChannelType.EMAIL,
                NotificationType.DELAYED_BILL_DELIVERY,
                "Delayed Bill Notice - Mahadiscom", params);

        return buildResponse("Delayed bill notification queued");
    }

    // ─── Private Helper Methods ───────────────────────────────────────────

    private void sendOnBothChannels(User user, NotificationType type,
                                    String subject, Map<String, String> params) {
        sendOnChannel(user, ChannelType.EMAIL,    type, subject, params);
        sendOnChannel(user, ChannelType.WHATSAPP, type, subject, params);
    }

    private void sendOnChannel(User user, ChannelType channel,
                               NotificationType type, String subject,
                               Map<String, String> params) {

        String recipient = channel == ChannelType.EMAIL
                ? user.getEmail()
                : user.getPhoneNumber();

        if (recipient == null || recipient.isBlank()) {
            log.warn("⚠️ Skipping {} — no {} for user {}",
                    type, channel, user.getId());
            return;
        }

        String rawTemplate = fileTemplateLoader.load(type, channel);
        String finalMessage = templateEngine.process(rawTemplate, params);

        Notification notification = Notification.builder()
                .recipient(recipient)
                .channelType(channel)
                .message(finalMessage)
                .status(NotificationStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();

        Notification saved = notificationRepository.save(notification);
        asyncNotificationService.sendAsync(saved, subject);
    }

    private User getUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException(
                        "User not found: " + userId));
    }

    private NotificationResponse buildResponse(String message) {
        return NotificationResponse.builder()
                .message(message)
                .status(NotificationStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
    }
}