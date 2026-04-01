/*
package com.prathmesh.notificationapp.notification.strategy;

import com.prathmesh.notificationapp.notification.entity.Notification;
import com.prathmesh.notificationapp.notification.enumtype.ChannelType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.PublishRequest;

@Component
@RequiredArgsConstructor
public class SmsNotificationStrategy implements NotificationStrategy{

    private final SnsClient snsClient;

    @Override
    public void send(Notification notification) {

        System.out.println("SMS strategy triggered");

        */
/*PublishRequest publishRequest = PublishRequest.builder()
                .message(notification.getMessage())
                .phoneNumber(notification.getRecipient())
                .build();

        var response = snsClient.publish(publishRequest);*//*


//        System.out.println("SNS Message ID: " + response.messageId());

    }

    @Override
    public ChannelType getChannelType() {
        return ChannelType.SMS;
    }
}
*/
