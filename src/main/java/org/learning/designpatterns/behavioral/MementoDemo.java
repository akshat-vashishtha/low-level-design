package org.learning.designpatterns.behavioral;


import java.util.ArrayDeque;
import java.util.Deque;

public class MementoDemo {

    public static void main(String[] args) {
        Order order = new Order("ORD-101", "ORDER_CREATED", 5000, "PENDING");
        OrderHistory history = new OrderHistory();

        // Initial state snapshot
        history.save(order);

        // Payment confirmed
        order.setStatus("PAYMENT_CONFIRMED");
        order.setPaymentStatus("SUCCESS");
        history.save(order);

        // Inventory reserved
        order.setStatus("INVENTORY_RESERVED");
        history.save(order);

        // Shipping initiated
        order.setStatus("SHIPPING_INITIATED");
        System.out.println("Current Order:");
        order.print();

        // Restore previous state
        order.restore(history.undo());
        System.out.println("\nAfter Undo:");
        order.print();
    }
}

class Order {

    private String orderId;
    private String status;
    private double amount;
    private String paymentStatus;

    public Order(String orderId, String status, double amount, String paymentStatus) {
        this.orderId = orderId;
        this.status = status;
        this.amount = amount;
        this.paymentStatus = paymentStatus;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public void print() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Status: " + status);
        System.out.println("Amount: " + amount);
        System.out.println("Payment Status: " + paymentStatus);
    }

    public Memento createMemento() {
        return new Memento(this);
    }

    public void restore(Memento memento) {
        this.orderId = memento.getOrderId();
        this.status = memento.getStatus();
        this.amount = memento.getAmount();
        this.paymentStatus = memento.getPaymentStatus();
    }

    class Memento {

        private final String orderId;
        private final String status;
        private final double amount;
        private final String paymentStatus;

        private Memento(Order order) {
            this.orderId = order.orderId;
            this.status = order.status;
            this.amount = order.amount;
            this.paymentStatus = order.paymentStatus;
        }

        private String getOrderId() {
            return orderId;
        }

        private String getStatus() {
            return status;
        }

        private double getAmount() {
            return amount;
        }

        private String getPaymentStatus() {
            return paymentStatus;
        }
    }
}

class OrderHistory {

    private final Deque<Order.Memento> stack = new ArrayDeque<>();

    void save(Order order) {
        stack.push(order.createMemento());
    }

    Order.Memento undo() {
        if (stack.isEmpty()) {
            throw new IllegalStateException("No previous state available");
        }

        return stack.pop();
    }
}
