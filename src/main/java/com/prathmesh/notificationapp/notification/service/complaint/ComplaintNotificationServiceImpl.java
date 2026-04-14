package com.prathmesh.notificationapp.notification.service.complaint;

import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.dto.complaint.ComplaintRequest;
import com.prathmesh.notificationapp.notification.entity.Notification;
import com.prathmesh.notificationapp.notification.enumtype.ChannelType;
import com.prathmesh.notificationapp.notification.enumtype.NotificationStatus;
import com.prathmesh.notificationapp.notification.enumtype.NotificationType;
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
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class ComplaintNotificationServiceImpl
        implements ComplaintNotificationService {

    private final UserRepository           userRepository;
    private final NotificationRepository   notificationRepository;
    private final FileTemplateLoader       fileTemplateLoader;
    private final TemplateEngine           templateEngine;
    private final AsyncNotificationService asyncNotificationService;

    @Override
    public NotificationResponse complaintRegistered(ComplaintRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",      user.getName(),
                "complaintId",   request.getComplaintId(),
                "complaintType", request.getComplaintType(),
                "connectionId",  nullSafe(request.getConnectionId())
        );

        sendOnBothChannels(user,
                NotificationType.COMPLAINT_REGISTERED,
                "Complaint Registered - Mahadiscom",
                params);

        return buildResponse("Complaint registered notification sent");
    }

    @Override
    public NotificationResponse complaintAssigned(ComplaintRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",       user.getName(),
                "complaintId",    request.getComplaintId(),
                "complaintType",  request.getComplaintType(),
                "officerName",    nullSafe(request.getOfficerName()),
                "officerPhone",   nullSafe(request.getOfficerPhone()),
                "estimatedTime",  nullSafe(request.getEstimatedTime())
        );

        // Notify consumer
        sendOnBothChannels(user,
                NotificationType.COMPLAINT_ASSIGNED,
                "Officer Assigned - Mahadiscom",
                params);

        // Also notify the officer if officerUserId provided
        if (request.getOfficerUserId() != null) {
            notifyOfficer(request);
        }

        return buildResponse("Complaint assigned notification sent");
    }

    @Override
    public NotificationResponse officerStartedWork(ComplaintRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",      user.getName(),
                "complaintId",   request.getComplaintId(),
                "complaintType", request.getComplaintType(),
                "officerName",   nullSafe(request.getOfficerName()),
                "estimatedTime", nullSafe(request.getEstimatedTime())
        );

        sendOnBothChannels(user,
                NotificationType.COMPLAINT_OFFICER_STARTED,
                "Officer Started Work - Mahadiscom",
                params);

        return buildResponse("Officer started notification sent");
    }

    @Override
    public NotificationResponse complaintInProgress(ComplaintRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",      user.getName(),
                "complaintId",   request.getComplaintId(),
                "complaintType", request.getComplaintType(),
                "officerName",   nullSafe(request.getOfficerName()),
                "estimatedTime", nullSafe(request.getEstimatedTime())
        );

        sendOnBothChannels(user,
                NotificationType.COMPLAINT_IN_PROGRESS,
                "Complaint In Progress - Mahadiscom",
                params);

        return buildResponse("In progress notification sent");
    }

    @Override
    public NotificationResponse complaintResolved(ComplaintRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",      user.getName(),
                "complaintId",   request.getComplaintId(),
                "complaintType", request.getComplaintType(),
                "resolvedDate",  nullSafe(request.getResolvedDate()),
                "feedbackLink",  nullSafe(request.getFeedbackLink())
        );

        sendOnBothChannels(user,
                NotificationType.COMPLAINT_RESOLVED,
                "Complaint Resolved - Mahadiscom",
                params);

        return buildResponse("Complaint resolved notification sent");
    }

    @Override
    public NotificationResponse feedbackRequest(ComplaintRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",      user.getName(),
                "complaintId",   request.getComplaintId(),
                "complaintType", request.getComplaintType(),
                "feedbackLink",  nullSafe(request.getFeedbackLink())
        );

        // Feedback only on WhatsApp — higher open rate
        sendOnChannel(user,
                ChannelType.WHATSAPP,
                NotificationType.COMPLAINT_FEEDBACK,
                "Feedback Request - Mahadiscom",
                params);

        return buildResponse("Feedback request sent");
    }

    @Override
    public NotificationResponse complaintEscalated(ComplaintRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",          user.getName(),
                "complaintId",       request.getComplaintId(),
                "complaintType",     request.getComplaintType(),
                "escalationReason",  nullSafe(request.getEscalationReason())
        );

        sendOnBothChannels(user,
                NotificationType.COMPLAINT_ESCALATED,
                "Complaint Escalated - Mahadiscom",
                params);

        return buildResponse("Escalation notification sent");
    }

    @Override
    public NotificationResponse complaintLinkedToOutage(
            ComplaintRequest request) {

        User user = getUser(request.getUserId());

        Map<String, String> params = Map.of(
                "userName",      user.getName(),
                "complaintId",   request.getComplaintId(),
                "complaintType", request.getComplaintType(),
                "estimatedTime", nullSafe(request.getEstimatedTime())
        );

        sendOnBothChannels(user,
                NotificationType.COMPLAINT_LINKED_TO_OUTAGE,
                "Complaint Linked to Outage - Mahadiscom",
                params);

        return buildResponse("Linked to outage notification sent");
    }

    @Override
    public NotificationResponse sendFullJourneyUpdate(
            ComplaintRequest request, String stage) {

        return switch (stage.toUpperCase()) {
            case "REGISTERED"  -> complaintRegistered(request);
            case "ASSIGNED"    -> complaintAssigned(request);
            case "STARTED"     -> officerStartedWork(request);
            case "IN_PROGRESS" -> complaintInProgress(request);
            case "RESOLVED"    -> complaintResolved(request);
            case "FEEDBACK"    -> feedbackRequest(request);
            case "ESCALATED"   -> complaintEscalated(request);
            default -> throw new IllegalArgumentException(
                    "Unknown complaint stage: " + stage
                            + ". Valid: REGISTERED, ASSIGNED, STARTED, "
                            + "IN_PROGRESS, RESOLVED, FEEDBACK, ESCALATED");
        };
    }

    // ─── Private Helpers ──────────────────────────────────────────────────

    // Notify field officer when complaint assigned
    private void notifyOfficer(ComplaintRequest request) {
        try {
            User officer = getUser(request.getOfficerUserId());

            Map<String, String> officerParams = Map.of(
                    "userName",      officer.getName(),
                    "complaintId",   request.getComplaintId(),
                    "complaintType", request.getComplaintType(),
                    "connectionId",  nullSafe(request.getConnectionId())
            );

            // Officer gets WhatsApp only — faster
            sendOnChannel(officer,
                    ChannelType.WHATSAPP,
                    NotificationType.COMPLAINT_ASSIGNED,
                    "New Complaint Assigned - Mahadiscom",
                    officerParams);

            log.info("Officer {} notified for complaint {}",
                    officer.getId(), request.getComplaintId());

        } catch (Exception ex) {
            log.warn("Could not notify officer {} — {}",
                    request.getOfficerUserId(), ex.getMessage());
        }
    }

    private void sendOnBothChannels(User user, NotificationType type,
                                    String subject,
                                    Map<String, String> params) {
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
            log.warn("Skipping {} — no {} for user {}",
                    type, channel, user.getId());
            return;
        }

        try {
            String rawTemplate  = fileTemplateLoader.load(type, channel);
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

            log.info("Queued | User: {} | Channel: {} | Type: {}",
                    user.getId(), channel, type);

        } catch (Exception ex) {
            log.error("Failed | User: {} | Type: {} | Reason: {}",
                    user.getId(), type, ex.getMessage());
        }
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

    private String nullSafe(String value) {
        return value != null ? value : "N/A";
    }
}