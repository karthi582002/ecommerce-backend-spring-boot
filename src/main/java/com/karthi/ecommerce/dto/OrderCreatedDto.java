package com.karthi.ecommerce.dto;

public class OrderCreatedDto {
    private String orderId;

    public OrderCreatedDto(String orderId) {
        this.orderId = orderId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
}
