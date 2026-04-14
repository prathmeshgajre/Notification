package com.prathmesh.notificationapp.notification.service.meter;

import com.prathmesh.notificationapp.notification.dto.NotificationResponse;
import com.prathmesh.notificationapp.notification.dto.meter.*;

public interface MeterNotificationService {

    NotificationResponse meterReadingSchedule(MeterReadingRequest request);
    NotificationResponse meterReaderAssigned(MeterReadingRequest request);
    NotificationResponse meterReadingCompleted(MeterReadingRequest request);
    NotificationResponse meterReadingFailed(MeterReadingRequest request);
    NotificationResponse meterTamperingAlert(MeterReadingRequest request);
    NotificationResponse smartMeterOffline(SmartMeterAlertRequest request);
    NotificationResponse smartMeterBatteryLow(SmartMeterAlertRequest request);
}