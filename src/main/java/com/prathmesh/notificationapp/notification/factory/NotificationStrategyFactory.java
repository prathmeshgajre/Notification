package com.prathmesh.notificationapp.notification.factory;

import com.prathmesh.notificationapp.notification.enumtype.ChannelType;
import com.prathmesh.notificationapp.notification.strategy.NotificationStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class NotificationStrategyFactory {

    // Spring injects ALL NotificationStrategy beans automatically
    private final List<NotificationStrategy> strategies;

    public NotificationStrategy getStrategy(ChannelType channelType) {
        return strategies.stream()
                .filter(s -> s.getChannelType() == channelType)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "No strategy found for channel: " + channelType));
    }

}
