package br.com.order_service.domain.entity;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private Long id;
    private Long customerId;
    private List<OrderItem> items = new ArrayList<>();
    private String currency;
    private boolean isConfirmed = false;

    public Order() {
    }

    public Order(Long id, Long customerId, String currency) {
        this.id = id;
        this.customerId = customerId;
        this.currency = currency;
    }

    public void addIem(String product, int quantity, double unitPrice) {
        items.add(new OrderItem(product, quantity, unitPrice));
    }

    public Long getId() {
        return id;
    }

    public List<OrderItem> items() {
        return items;
    }

    public boolean isConfirmed() {
        return isConfirmed;
    }

    public String getCurrency() {
        return currency;
    }
}
