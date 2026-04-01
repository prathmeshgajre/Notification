package com.prathmesh.notificationapp.notification.strategy;

import com.prathmesh.notificationapp.notification.entity.Notification;
import com.prathmesh.notificationapp.notification.enumtype.ChannelType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class EmailNotificationStrategy implements NotificationStrategy{

    private final JavaMailSender mailSender;

    @Override
    public void send(Notification notification) {

        try{
            SimpleMailMessage mail = new SimpleMailMessage();
            mail.setTo(notification.getRecipient());
            mail.setSubject("Notification from App");
            mail.setText(notification.getMessage());

            mailSender.send(mail);

            System.out.println("Email send successfully");

        }catch (Exception e){
            log.error("Failed to send email to: {} | Reason: {}",
                    notification.getRecipient(), e.getMessage(), e);
            throw e;
        }

    }

    @Override
    public ChannelType getChannelType() {
        return ChannelType.EMAIL;
    }
}
