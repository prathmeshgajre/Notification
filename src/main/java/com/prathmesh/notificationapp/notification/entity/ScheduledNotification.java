package com.prathmesh.notificationapp.notification.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "scheduled_notifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ScheduledNotification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String userIds;

    @Column(columnDefinition = "TEXT")
    private String message;

    private String subject;

    private LocalDateTime scheduledAt;

    private boolean processed;

    private LocalDateTime createdAt;

}
