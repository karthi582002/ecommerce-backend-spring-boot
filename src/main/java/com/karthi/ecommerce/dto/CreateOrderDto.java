package com.karthi.ecommerce.dto;

import java.util.List;

public class CreateOrderDto {
    public List<OrderItemDto> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItemDto> orderItems) {
        this.orderItems = orderItems;
    }

    private List<OrderItemDto> orderItems;
}
