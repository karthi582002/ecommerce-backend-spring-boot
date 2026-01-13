package com.karthi.ecommerce.repository;

import com.karthi.ecommerce.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {
    Optional<Order> findByReferenceNumber(String referenceNumber);
}
