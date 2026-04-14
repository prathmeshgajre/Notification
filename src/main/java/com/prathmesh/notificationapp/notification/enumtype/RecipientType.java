package com.prathmesh.notificationapp.notification.enumtype;

public enum RecipientType {

    INDIVIDUAL,     // single user by userId
    AREA,           // all users in area/zone/ward
    CONNECTION,     // specific connectionId
    SOCIETY,        // only society secretary
    FIELD_OFFICER   // officer assigned to complaint
}
