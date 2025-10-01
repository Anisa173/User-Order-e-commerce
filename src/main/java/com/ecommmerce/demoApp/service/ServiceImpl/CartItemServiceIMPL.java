package com.ecommmerce.demoApp.service.ServiceImpl;

import com.ecommmerce.demoApp.dto.CartItemRequest;
import com.ecommmerce.demoApp.model.CartItem;
import com.ecommmerce.demoApp.model.Product;
import com.ecommmerce.demoApp.model.User;
import com.ecommmerce.demoApp.repository.CartRepository;
import com.ecommmerce.demoApp.repository.ProductRepository;
import com.ecommmerce.demoApp.repository.UserRepository;
import com.ecommmerce.demoApp.service.CartItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class CartItemServiceIMPL implements CartItemService {

    private final CartRepository cartitemrepo;
    private final UserRepository userRepo;
    private final ProductRepository productRepo;

    @Override
    public Boolean addToCartItem(String userId, CartItemRequest request) {

        Optional<Product> productOpt = productRepo.findById(request.getProductById());
        Optional<User> userOptional = null;
        if (productOpt.isEmpty()) {
            return false;
        } else if (productOpt.isPresent()) {
            Product product = productOpt.get();
            if (product.getStockQuantity() < request.getQuantity()) {
                return false;
            }

            userOptional = userRepo.findById(Integer.valueOf(userId));
            if (userOptional.isEmpty()) {
                return false;
            } else if (userOptional.isPresent()) {
                User user = userOptional.get();

                CartItem existingCartItem = cartitemrepo.findByUserAndProd(user, product);
                if (existingCartItem != null) {
                    //update quantity
                    existingCartItem.setQuantity((int) (existingCartItem.getQuantity() + request.getQuantity()));
                    existingCartItem.setPrice(product.getPrice().multiply(existingCartItem.getPrice()));
                    cartitemrepo.save(existingCartItem);

                } else {
                    //Create a new cartItem
                    CartItem newCartItem = new CartItem();
                    newCartItem.setUser(user);
                    newCartItem.setProduct(product);
                    newCartItem.setQuantity(Math.toIntExact(request.getQuantity()));
                    newCartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(newCartItem.getQuantity())));
                    cartitemrepo.save(newCartItem);

                }
            }
        }
        return true;
    }

    @Override
    public boolean removeFomCartItem(String userId, Long productId) {
        Optional<Product> productOpt = productRepo.findById(productId);
        Optional<User> userOptional = userRepo.findById(Integer.valueOf(userId));
        if (productOpt.isPresent() && userOptional.isPresent()) {
            cartitemrepo.deleteByUserAndProduct(productOpt.get(), userOptional.get());
            return true;
        }
        return false;
    }

    @Override
    public List<CartItem> fetchItems(String userId) {
        return userRepo.findById(Integer.valueOf(userId))
                .map(cartitemrepo::findCartItemsByUser)
                .orElseGet(List::of);
    }

    @Override
    public List<CartItem> getCartByuserId(String userId) {
        return userRepo.findById(Integer.valueOf(userId))
                .map(cartitemrepo::findCartItemsByUser)
                .orElseGet(List::of);
    }

    @Override
    public void clearCart(String userId) {
        userRepo.findById(Integer.valueOf(userId)).ifPresent(cartitemrepo::deleteByUser);
    }


}




