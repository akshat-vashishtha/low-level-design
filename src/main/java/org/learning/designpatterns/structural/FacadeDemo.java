package org.learning.designpatterns.structural;

public class FacadeDemo {

    public static void main(String[] args) {
        OrderFacade orderFacade = new OrderFacade();
        orderFacade.placeOrder("LAPTOP-101", 50000, "customer@gmail.com");
    }

}

class OrderFacade {

    private final InventoryService inventoryService;
    private final PaymentService paymentService;
    private final ShippingService shippingService;
    private final NotificationService notificationService;

    public OrderFacade() {
        this.inventoryService = new InventoryService();
        this.paymentService = new PaymentService();
        this.shippingService = new ShippingService();
        this.notificationService = new NotificationService();
    }

    public void placeOrder(String productId, double amount, String customerEmail) {
        if (!inventoryService.checkStock(productId)) {
            System.out.println("Product out of stock!");
            return;
        }
        paymentService.processPayment(amount);
        shippingService.createShipment(productId);
        notificationService.sendConfirmation(customerEmail);
        System.out.println("Order placed successfully!");
    }

}

class InventoryService {
    public boolean checkStock(String productId) {
        System.out.println("Checking product stock...");
        return true;
    }
}

class PaymentService {
    public void processPayment(double amount) {
        System.out.println("Processing payment: " + amount);
    }
}

class ShippingService {
    public void createShipment(String productId) {
        System.out.println("Creating shipment...");
    }
}

class NotificationService {
    public void sendConfirmation(String customerEmail) {
        System.out.println("Sending order confirmation...");
    }
}

