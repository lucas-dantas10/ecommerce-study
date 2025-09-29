package br.com.payment_service.domain.entity;

public class Payment {

    private Long id;
    private Long orderId;
    private double amount;

    public Payment() {
    }

    public Payment(Long id, Long orderId, double amount) {
        this.id = id;
        this.orderId = orderId;
        this.amount = amount;
    }

    public Long getId() {
        return id;
    }

    public Long getOrderId() {
        return orderId;
    }

    public double getAmount() {
        return amount;
    }
}
