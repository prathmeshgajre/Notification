package com.prathmesh.notificationapp.notification.enumtype;

public enum NotificationPriority {

    CRITICAL,  // Safety, Emergency — immediate, both channels
    HIGH,      // Billing, Outage — async, both channels
    MEDIUM,    // Complaints, Meter — async, preferred channel
    LOW        // Reminders — async, email only
}
