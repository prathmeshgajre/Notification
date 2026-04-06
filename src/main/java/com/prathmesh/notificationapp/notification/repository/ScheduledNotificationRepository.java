package com.prathmesh.notificationapp.notification.repository;

import com.prathmesh.notificationapp.notification.entity.ScheduledNotification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ScheduledNotificationRepository extends JpaRepository<ScheduledNotification, Long> {

    List<ScheduledNotification> findAllByProcessedFalseAndScheduledAtBefore(LocalDateTime now);

}