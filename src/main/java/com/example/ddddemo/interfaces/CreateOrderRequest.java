package com.example.ddddemo.interfaces;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class CreateOrderRequest {
    private List<OrderItemDto> items;

    @Data
    public static class OrderItemDto {
        private String productId;
        private String productName;
        private BigDecimal price;
        private Integer quantity;
    }
}
