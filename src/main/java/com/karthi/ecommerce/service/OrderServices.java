package com.karthi.ecommerce.service;

import com.karthi.ecommerce.dto.CreateOrderDto;
import com.karthi.ecommerce.dto.OrderCreatedDto;
import com.karthi.ecommerce.dto.OrderItemDto;
import com.karthi.ecommerce.entity.Order;
import com.karthi.ecommerce.entity.OrderItem;
import com.karthi.ecommerce.entity.Product;
import com.karthi.ecommerce.repository.OrderRepository;
import com.karthi.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderServices {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private OrderRepository orderRepository;


    public OrderCreatedDto createOrder(CreateOrderDto createOrderDto){
        Order order = new Order();
        order.setStatus("PENDING");
        double totalItemsAmount = 0.0;

        for (OrderItemDto item : createOrderDto.getOrderItems()){
            OrderItem orderItem = new OrderItem();
            orderItem.setName(item.getName());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setImage(item.getImage());
            orderItem.setPrice(item.getPrice());
            orderItem.setQuantity(item.getQuantity());
            totalItemsAmount += orderItem.getQuantity() * orderItem.getPrice();
            Product product = productRepository.findById(item.getProductId()).orElseThrow(() -> new RuntimeException("Product Id Not found"));
            orderItem.setProduct(product);
            order.getOrderItems().add(orderItem);
        }
        order.setTotalItemsAmount(totalItemsAmount);
        double taxAmount = 10.0;
        double totalAmount = totalItemsAmount + taxAmount;
        order.setTotalAmount(totalAmount);
        order.setTaxAmount(taxAmount);
        String orderId = UUID.randomUUID().toString();
        order.setReferenceNumber(orderId);
        orderRepository.save(order);
        return new OrderCreatedDto(orderId);
    }

    public Order getOrder(String referenceNumber) {
        return orderRepository.findByReferenceNumber(referenceNumber).orElseThrow(() -> new RuntimeException("Order Id Not found"));
    }
}
