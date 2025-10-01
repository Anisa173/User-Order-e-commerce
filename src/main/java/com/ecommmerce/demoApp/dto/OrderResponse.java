package com.ecommmerce.demoApp.dto;

import com.ecommmerce.demoApp.model.LocalDatetime;
import com.ecommmerce.demoApp.model.OrderItem;
import com.ecommmerce.demoApp.model.OrderStatus;
import com.ecommmerce.demoApp.model.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
@RequiredArgsConstructor
@AllArgsConstructor
@NoArgsConstructor
@Data
public class OrderResponse {
    private Long id;
    //private User user;
    private BigDecimal totalAmount;
    private List<OrderItemDto> orderItems;
    private OrderStatus status;
    private LocalDatetime createdAt;



}

