package com.example.ddddemo.infrastructure.persistence;

import com.example.ddddemo.domain.model.Order;
import com.example.ddddemo.domain.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class OrderRepositoryImpl implements OrderRepository {

    private final SpringDataJpaOrderRepository springDataJpaOrderRepository;

    @Override
    public Order save(Order order) {
        return springDataJpaOrderRepository.save(order);
    }

    @Override
    public Optional<Order> findById(Long id) {
        return springDataJpaOrderRepository.findById(id);
    }

    @Override
    public Optional<Order> findByOrderNo(String orderNo) {
        return springDataJpaOrderRepository.findByOrderNo(orderNo);
    }
}
