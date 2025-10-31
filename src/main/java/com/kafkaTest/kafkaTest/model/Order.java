package com.kafkaTest.kafkaTest.model;

public class Order {
    private String orderId;
    private String customer;
    private String items;
    private String address;
    private double price;

    public Order() {
    }

    public Order(String orderId, String customer, String items, String address, double price) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = items;
        this.address = address;
        this.price = price;
        // ajouter timestamp
        // ajouter localisation
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public String getItems() {
        return items;
    }

    public void setItems(String items) {
        this.items = items;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                ", customer='" + customer + '\'' +
                ", items='" + items + '\'' +
                ", address='" + address + '\'' +
                ", price=" + price +
                '}';
    }
}
