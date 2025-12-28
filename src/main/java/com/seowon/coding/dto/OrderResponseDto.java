package com.seowon.coding.dto;

import com.seowon.coding.domain.model.Order;
import com.seowon.coding.domain.model.Order.OrderStatus;
import com.seowon.coding.domain.model.OrderItem;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
@Builder
@AllArgsConstructor
public class OrderResponseDto {

    private final String customerName;

    private String customerEmail;

    private OrderStatus status;

    private LocalDateTime orderDate;

    private List<OrderItem> items = new ArrayList<>();

    private BigDecimal totalAmount;

    // 파라미터 다시 설정
    public static OrderResponseDto createByDto(Order order) {
        return OrderResponseDto.builder()
                .customerName(order.getCustomerName())
                .customerEmail(order.getCustomerEmail())
                .status(order.getStatus())
                .orderDate(order.getOrderDate())
                .items(order.getItems())
                .totalAmount(order.getTotalAmount())
                .build();
    }
}
