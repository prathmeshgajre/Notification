package com.prathmesh.notificationapp.notification.strategy;

import com.prathmesh.notificationapp.notification.entity.Notification;
import com.prathmesh.notificationapp.notification.enumtype.ChannelType;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class WhatsappNotificationStrategy implements NotificationStrategy{

    @Value("${twilio.account.sid}")
    private String accountSid;
    @Value("${twilio.auth.token}")
    private String authToken;
    @Value("${twilio.whatsapp.from}")
    private String fromNumber;


    @PostConstruct
    public void init(){
        Twilio.init(accountSid, authToken);
    }


    @Override
    public void send(Notification notification) {

        try {
            String toNumber = notification.getRecipient().startsWith("whatsapp:")
                    ? notification.getRecipient()
                    : "whatsapp:" + notification.getRecipient();

            Message message = Message.creator(
                    new PhoneNumber(toNumber),
                    new PhoneNumber(fromNumber),
                    notification.getMessage()
            ).create();

            log.info("WhatsApp sent to: {} | SID: {}", notification.getRecipient(), message.getSid());
        } catch (Exception e) {
            log.error("WhatsApp failed to: {} | Reason: {}",
                    notification.getRecipient(), e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public ChannelType getChannelType() {
        return ChannelType.WHATSAPP;
    }
}

