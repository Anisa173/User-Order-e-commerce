package com.ecommmerce.demoApp.service;

import com.ecommmerce.demoApp.dto.CartItemRequest;
import com.ecommmerce.demoApp.model.CartItem;

import java.util.List;

public interface CartItemService {
    public Boolean addToCartItem(String userId, CartItemRequest request);

  public  boolean removeFomCartItem(String userId, Long productId);

  public List<CartItem> fetchItems(String userId);

    List<CartItem> getCartByuserId(String userId);

    public void clearCart(String userId);
}
