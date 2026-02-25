package com.example.ddddemo;

import com.example.ddddemo.application.OrderApplicationService;
import com.example.ddddemo.domain.model.Order;
import com.example.ddddemo.domain.model.OrderItem;
import com.example.ddddemo.domain.model.OrderStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class DddDemoApplicationTests {

	@Autowired
	private OrderApplicationService orderApplicationService;

	@Test
	void testOrderProcess() {
		// 1. Create Order
		OrderItem item1 = OrderItem.builder()
				.productId("P001")
				.productName("MacBook Pro")
				.price(new BigDecimal("19999.00"))
				.quantity(1)
				.build();
		OrderItem item2 = OrderItem.builder()
				.productId("P002")
				.productName("iPhone 15")
				.price(new BigDecimal("6999.00"))
				.quantity(2)
				.build();

		Long orderId = orderApplicationService.createOrder(List.of(item1, item2));
		assertNotNull(orderId);

		// 2. Verify Order
		Order order = orderApplicationService.getOrder(orderId);
		assertEquals(OrderStatus.CREATED, order.getStatus());
		assertEquals(new BigDecimal("33997.00"), order.getTotalAmount());

		// 3. Pay Order
		orderApplicationService.payOrder(orderId);
		order = orderApplicationService.getOrder(orderId);
		assertEquals(OrderStatus.PAID, order.getStatus());
	}

}
