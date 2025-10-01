package com.ecommmerce.demoApp.repository;

import com.ecommmerce.demoApp.dto.ProductResponse;
import com.ecommmerce.demoApp.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long> {
    List<ProductResponse> findActiveByActiveTrue();
}
