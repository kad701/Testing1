package org.example;

public class Order {
    private int id;
    private String productName;
    private int quantity;
    private double unitPrice;

    public int getId() {
        return id;
    }

    public Order(int id, String productName, int quantity, double unitPrice) {
        this.id = id;
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }
    public double getTotalPrice(){
        return quantity*unitPrice;
    }
}
