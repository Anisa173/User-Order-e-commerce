package com.ecommmerce.demoApp.service;

import com.ecommmerce.demoApp.dto.OrderResponse;

import java.util.Optional;

public interface OrderService {
public Optional<OrderResponse> createOrder(String userId) throws Exception;

}
