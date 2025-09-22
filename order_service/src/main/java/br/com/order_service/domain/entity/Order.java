package br.com.order_service.domain.entity;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private Long id;
    private List<OrderItem> items = new ArrayList<>();
    private boolean isConfirmed = false;

    public Order() {
    }

    public Order(Long id) {
        this.id = id;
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
}
