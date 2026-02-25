package com.example.ddddemo.domain.repository;

import com.example.ddddemo.domain.model.Order;
import java.util.Optional;

public interface OrderRepository {
    Order save(Order order);
    Optional<Order> findById(Long id);
    Optional<Order> findByOrderNo(String orderNo);
}
