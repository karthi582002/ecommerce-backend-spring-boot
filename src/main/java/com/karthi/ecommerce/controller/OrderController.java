package com.karthi.ecommerce.controller;


import com.karthi.ecommerce.dto.CreateOrderDto;
import com.karthi.ecommerce.dto.OrderCreatedDto;
import com.karthi.ecommerce.entity.Order;
import com.karthi.ecommerce.service.OrderServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired
    private OrderServices orderService;
    @PostMapping
    public ResponseEntity<OrderCreatedDto> createOrder(@RequestBody CreateOrderDto createOrderDto) {
        OrderCreatedDto order = orderService.createOrder(createOrderDto);
        return ResponseEntity.status(HttpStatus.OK).body(order);
    }
    @GetMapping("/{referenceNumber}")
    public ResponseEntity<Order> getOrder(@PathVariable String referenceNumber) {
        System.out.println(referenceNumber);
        Order order = orderService.getOrder(referenceNumber);
        return ResponseEntity.status(HttpStatus.OK).body(order);
    }

}
