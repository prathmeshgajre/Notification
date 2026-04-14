package com.prathmesh.notificationapp.notification.exception;

public class TemplateNotFoundException extends RuntimeException {

    public TemplateNotFoundException(String templateName, String channel) {
        super("Template not found: " + templateName
                + " for channel: " + channel
                + ". Make sure the file exists in resources/templates/");
    }
}
