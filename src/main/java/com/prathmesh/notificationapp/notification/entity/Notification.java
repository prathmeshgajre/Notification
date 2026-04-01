package com.prathmesh.notificationapp.notification.entity;

import com.prathmesh.notificationapp.notification.enumtype.ChannelType;
import com.prathmesh.notificationapp.notification.enumtype.NotificationStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String recipient;

    @Enumerated(EnumType.STRING)
    private ChannelType channelType;

    @Column(columnDefinition = "TEXT")
    private String message;

    private NotificationStatus status;

    @Column(columnDefinition = "TEXT")
    private String errorMessage;

    private LocalDateTime createdAt;


}
