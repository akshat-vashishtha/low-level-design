
package org.learning.designpatterns.behavioral;

public class VisitorDemo {

    public static void main(String[] args) {
        Product[] products = {new Electronics(50000), new Clothing(2000), new Furniture(15000)};

        Visitor taxVisitor = new TaxVisitor();
        Visitor discountVisitor = new DiscountVisitor();

        System.out.println("===== TAX CALCULATION =====");
        for (Product product : products) {
            product.accept(taxVisitor);
        }

        System.out.println("\n===== DISCOUNT CALCULATION =====");
        for (Product product : products) {
            product.accept(discountVisitor);
        }
    }
}

// Existing object structure
interface Product {
    void accept(Visitor visitor);
    double getPrice();
}

class Electronics implements Product {

    private double price;

    public Electronics(double price) {
        this.price = price;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public double getPrice() {
        return price;
    }
}

class Clothing implements Product {

    private double price;

    public Clothing(double price) {
        this.price = price;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public double getPrice() {
        return price;
    }
}

class Furniture implements Product {

    private double price;

    public Furniture(double price) {
        this.price = price;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public double getPrice() {
        return price;
    }
}

// Visitor contract
interface Visitor {
    void visit(Electronics electronics);
    void visit(Clothing clothing);
    void visit(Furniture furniture);
}

// Tax operation
class TaxVisitor implements Visitor {

    @Override
    public void visit(Electronics electronics) {
        double tax = electronics.getPrice() * 0.18;
        System.out.println("Electronics Tax: " + tax);
    }

    @Override
    public void visit(Clothing clothing) {
        double tax = clothing.getPrice() * 0.05;
        System.out.println("Clothing Tax: " + tax);
    }

    @Override
    public void visit(Furniture furniture) {
        double tax = furniture.getPrice() * 0.12;
        System.out.println("Furniture Tax: " + tax);
    }
}

// Discount operation
class DiscountVisitor implements Visitor {

    @Override
    public void visit(Electronics electronics) {
        double discount = electronics.getPrice() * 0.10;
        System.out.println("Electronics Discount: " + discount);
    }

    @Override
    public void visit(Clothing clothing) {
        double discount = clothing.getPrice() * 0.20;
        System.out.println("Clothing Discount: " + discount);
    }

    @Override
    public void visit(Furniture furniture) {
        double discount = furniture.getPrice() * 0.15;
        System.out.println("Furniture Discount: " + discount);
    }
}
