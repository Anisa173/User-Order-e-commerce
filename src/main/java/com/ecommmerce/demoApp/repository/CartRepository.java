package com.ecommmerce.demoApp.repository;

import com.ecommmerce.demoApp.model.CartItem;
import com.ecommmerce.demoApp.model.Product;
import com.ecommmerce.demoApp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> product(Product product);

    CartItem findByUserAndProd(User user, Product product);

    CartItem deleteByUserAndProduct(Product product, User user);

    List<CartItem> findCartItemsByUser(User user);

    public void deleteByUser(User user);
}
