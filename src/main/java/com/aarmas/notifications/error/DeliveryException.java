package com.aarmas.notifications.error;

public class DeliveryException extends NotificationException {

    public DeliveryException(String message, Throwable cause) { super(message, cause); }
    public DeliveryException(String message) { super(message); }

}