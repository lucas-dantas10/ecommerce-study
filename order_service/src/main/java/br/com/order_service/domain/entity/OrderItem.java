package br.com.order_service.domain.entity;

public class OrderItem {

    private Long id;
    private String product;
    private int quantity;
    private double price;

    public OrderItem(String product, int quantity, double price) {
        this.id = Double.doubleToLongBits(Math.random());
        this.product = product;
        this.quantity = quantity;
        this.price = price;
    }

    public OrderItem(Long id, String product, int quantity, double price) {
        this.id = id;
        this.product = product;
        this.quantity = quantity;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public double getTotalPrice() {
        return price * quantity;
    }

    public String getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }
}
