package com.ecommmerce.demoApp.repository;

import com.ecommmerce.demoApp.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,Long> {
}
