package com.prathmesh.notificationapp.notification.strategy;

import com.prathmesh.notificationapp.notification.entity.Notification;
import com.prathmesh.notificationapp.notification.enumtype.ChannelType;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class EmailNotificationStrategy implements NotificationStrategy{

    private final JavaMailSender mailSender;

    @Override
    public void send(Notification notification) {
        sendWithSubject(notification, "Notification from Mahadiscom");
    }

    public void sendWithSubject(Notification notification, String subject) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(
                    mimeMessage, true, "UTF-8");

            helper.setTo(notification.getRecipient());
            helper.setSubject(subject);

            // Auto-detect HTML vs plain text
            boolean isHtml = notification.getMessage().trim().startsWith("<");
            helper.setText(notification.getMessage(), isHtml);

            mailSender.send(mimeMessage);
            log.info("Email sent to: {}", notification.getRecipient());

        } catch (MessagingException ex) {
            log.error("Email failed to: {} | Reason: {}",
                    notification.getRecipient(), ex.getMessage(), ex);
            throw new RuntimeException(
                    "Email delivery failed: " + ex.getMessage(), ex);
        }
    }

    @Override
    public ChannelType getChannelType() {
        return ChannelType.EMAIL;
    }
}
