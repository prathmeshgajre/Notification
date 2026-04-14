package com.prathmesh.notificationapp.notification.dto.meter;

import com.prathmesh.notificationapp.notification.dto.BaseNotificationRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class MeterReadingRequest extends BaseNotificationRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotBlank(message = "Connection ID is required")
    private String connectionId;

    @NotBlank(message = "Date is required")
    private String date;

    private String startTime;
    private String endTime;
    private String readerName;
    private String readerPhone;
    private String unitsRead;
    private String previousReading;
    private String currentReading;
    private String failureReason;    // used when reading failed
    private String meterId;
}