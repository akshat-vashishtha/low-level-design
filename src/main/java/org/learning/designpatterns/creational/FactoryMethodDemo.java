package org.learning.designpatterns.creational;

// It's a extension of SimpleFactory Design Pattern demo (Notification, EmailNotification, SmsNotification & PushNotification exist in that example)
public class FactoryMethodDemo {

    public static void main(String[] args) {
        NotificationFactoryMethod notificationFactoryMethod = new WhatsAppNotificationFactory();
        Notification notification = notificationFactoryMethod.createNotification();
        notification.send("Hi");
    }

}

abstract class  NotificationFactoryMethod {
    public abstract Notification createNotification();
}

class EmailNotificationFactory extends NotificationFactoryMethod {
    @Override
    public Notification createNotification() {
        return new EmailNotification();
    }
}

class SmsNotificationFactory extends NotificationFactoryMethod {
    @Override
    public Notification createNotification() {
        return new SmsNotification();
    }
}

class PushNotificationFactory extends NotificationFactoryMethod {
    @Override
    public Notification createNotification() {
        return new PushNotification();
    }
}

class WhatsAppNotificationFactory extends NotificationFactoryMethod {

    @Override
    public Notification createNotification() {
        return new WhatsAppNotification();
    }

}


