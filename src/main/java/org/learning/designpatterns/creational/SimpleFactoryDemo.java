package org.learning.designpatterns.creational;

public class SimpleFactoryDemo {

    public static void main(String[] args) {
        Notification notification = NotificationFactory.createNotification(NotificationType.PUSH);
        notification.send("Hello");
    }

}

interface Notification {
    void send(String message);
}

class EmailNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Sending Email Notification :: " + message);
    }
}

class SmsNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Sending SMS Notification:: " + message);
    }
}

class PushNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Sending Push Notification:: " + message);
    }
}

class WhatsAppNotification implements Notification {

    @Override
    public void send(String message) {
        System.out.println("Sending Whats App Notification:: " + message);
    }

}

enum NotificationType { EMAIL, SMS, PUSH}

class NotificationFactory {

    public static Notification createNotification(NotificationType type) {
        return switch (type) {
            case EMAIL -> new EmailNotification();
            case SMS -> new SmsNotification();
            case PUSH -> new PushNotification();
        };
    }
}