package com.example.ddddemo.application;

import com.example.ddddemo.domain.model.Order;
import com.example.ddddemo.domain.model.OrderItem;
import com.example.ddddemo.domain.model.OrderStatus;
import com.example.ddddemo.domain.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderApplicationService {

    private final OrderRepository orderRepository;

    @Transactional
    public Long createOrder(List<OrderItem> items) {
        Order order = Order.builder()
                .orderNo(UUID.randomUUID().toString())
                .createTime(LocalDateTime.now())
                .status(OrderStatus.CREATED)
                .items(items)
                .build();
        
        order.calculateTotalAmount();
        Order savedOrder = orderRepository.save(order);
        return savedOrder.getId();
    }

    @Transactional
    public void payOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("订单不存在"));
        
        order.pay();
        orderRepository.save(order);
    }

    public Order getOrder(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("订单不存在"));
    }
}
