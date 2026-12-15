package org.learning.designpatterns.structural;

import java.util.ArrayList;
import java.util.List;

public class CompositeDemo {

    public static void main(String[] args) {
        ProductItem laptop = new ProductItem("Laptop", 50000);
        ProductItem mouse = new ProductItem("Mouse", 1000);

        Order subOrder = new Order("Sub_Order");
        subOrder.add(laptop);
        subOrder.add(mouse);

        Order mainOrder = new Order("Main_Order");
        ProductItem keyBoard = new ProductItem("KeyBoard", 2000);

        mainOrder.add(subOrder);
        mainOrder.add(keyBoard);

        mainOrder.showDetails();
        System.out.println(mainOrder.totalPrice());
    }

}

interface OrderComponent {
    double totalPrice();
    void showDetails();
}

class ProductItem implements OrderComponent {

    private final String name;
    private final long price;

    public ProductItem(String name, long price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public double totalPrice() {
        return price;
    }

    @Override
    public void showDetails() {
        System.out.println("Product name :: " + name);
    }
}

class Order implements OrderComponent {

    private final String name;
    private List<OrderComponent> components = new ArrayList<>();

    public Order( String name) {
        this.name = name;
    }

    public void add(OrderComponent orderComponent) {
        components.add(orderComponent);
    }

    public void remove(OrderComponent orderComponent) {
        components.remove(orderComponent);
    }


    @Override
    public double totalPrice() {
        double totalPrice = 0;
        for (OrderComponent orderComponent : components) {
            totalPrice = totalPrice + orderComponent.totalPrice();
        }
        return totalPrice;
    }

    @Override
    public void showDetails() {
        System.out.println(name);
        for (OrderComponent orderComponent : components) {
            orderComponent.showDetails();
        }
    }
}