package com.prathmesh.notificationapp.notification.service.complaint;

import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.dto.complaint.ComplaintRequest;

public interface ComplaintNotificationService {

    NotificationResponse complaintRegistered(ComplaintRequest request);
    NotificationResponse complaintAssigned(ComplaintRequest request);
    NotificationResponse officerStartedWork(ComplaintRequest request);
    NotificationResponse complaintInProgress(ComplaintRequest request);
    NotificationResponse complaintResolved(ComplaintRequest request);
    NotificationResponse feedbackRequest(ComplaintRequest request);
    NotificationResponse complaintEscalated(ComplaintRequest request);
    NotificationResponse complaintLinkedToOutage(ComplaintRequest request);

    // Sends notification based on stage string
    // stage = "REGISTERED" / "ASSIGNED" / "IN_PROGRESS" / "RESOLVED"
    NotificationResponse sendFullJourneyUpdate(ComplaintRequest request, String stage);
}