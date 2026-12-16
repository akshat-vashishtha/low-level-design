package org.learning.designpatterns.creational;

import java.util.Map;

// It's a extension of SimpleFactory Design Pattern demo (Notification, EmailNotification, SmsNotification & PushNotification exist in that example)
public class FactoryMethodDemo {

    

    public static void main(String[] args) {
        String channel = "WHATSAPP";
        NotificationSender sender = Registry.getSender(channel);
        if (sender == null) {
            throw new IllegalArgumentException("Unsupported channel: " + channel);
        }

        OrderService orderService = new OrderService(sender);
        orderService.confirmOrder("ORD-101");
    }

}

class Registry {
    private static final Map<String, NotificationSender> SENDERS = Map.of(
            "EMAIL", new EmailNotificationSender(),
            "SMS", new SmsNotificationSender(),
            "PUSH", new PushNotificationSender(),
            "WHATSAPP", new WhatsAppNotificationSender()
    );

    public static NotificationSender getSender(String channel) {
        return SENDERS.get(channel);
    }
}

class OrderService {
    private final NotificationSender notificationSender;

    public OrderService(NotificationSender notificationSender) {
        this.notificationSender = notificationSender;
    }

    public void confirmOrder(String orderId) {
        notificationSender.notifyUser("Order " + orderId + " confirmed!");
    }
}

abstract class NotificationSender {

    public void notifyUser(String message) {
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("Message cannot be empty");
        }
        System.out.println("[Audit] Preparing notification...");
        Notification notification = createNotification();
        notification.send(message);
    }

    protected abstract Notification createNotification();
}

class EmailNotificationSender extends NotificationSender {
    @Override
    protected Notification createNotification() {
        return new EmailNotification();
    }
}

class SmsNotificationSender extends NotificationSender {
    @Override
    protected Notification createNotification() {
        return new SmsNotification();
    }
}

class PushNotificationSender extends NotificationSender {
    @Override
    protected Notification createNotification() {
        return new PushNotification();
    }
}

class WhatsAppNotificationSender extends NotificationSender {
    @Override
    protected Notification createNotification() {
        return new WhatsAppNotification();
    }
}


