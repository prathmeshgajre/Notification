package com.prathmesh.notificationapp.notification.service.billing;

import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.dto.billing.*;

public interface BillingNotificationService {

    NotificationResponse billGenerated(BillGeneratedRequest request);
    NotificationResponse highBillAlert(HighBillAlertRequest request);
    NotificationResponse lowBillAlert(HighBillAlertRequest request);
    NotificationResponse billDueReminder(BillDueReminderRequest request);
    NotificationResponse billOverdue(BillDueReminderRequest request);
    NotificationResponse paymentSuccessful(PaymentSuccessRequest request);
    NotificationResponse paymentFailed(PaymentFailedRequest request);
    NotificationResponse autoPayFailed(PaymentFailedRequest request);
    NotificationResponse billCorrectionIssued(BillGeneratedRequest request);
    NotificationResponse delayedBillDelivery(BillGeneratedRequest request);

}
