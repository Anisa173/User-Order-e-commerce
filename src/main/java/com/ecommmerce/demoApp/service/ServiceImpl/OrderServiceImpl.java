package com.ecommmerce.demoApp.service.ServiceImpl;

import com.ecommmerce.demoApp.dto.OrderItemDto;
import com.ecommmerce.demoApp.dto.OrderResponse;
import com.ecommmerce.demoApp.model.*;
import com.ecommmerce.demoApp.repository.OrderRepository;
import com.ecommmerce.demoApp.repository.UserRepository;
import com.ecommmerce.demoApp.service.CartItemService;
import com.ecommmerce.demoApp.service.OrderService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

@Service
public class OrderServiceImpl implements OrderService {

    private final CartItemService cService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public OrderServiceImpl(CartItemService cService, UserRepository userRepository, OrderRepository orderRepository) {
        this.cService = cService;
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    public Optional<OrderResponse> createOrder(String userId) throws Exception {
        //Validate for cartItems
        List<CartItem> cartItemList = cService.getCartByuserId(userId);
        if (cartItemList.isEmpty()) {
            return Optional.empty();
        }

        //Validate for user
        Optional<User> userOpt = userRepository.findById(Integer.valueOf(userId));
        User user = null;
        if (userOpt.isPresent()) {
            user = userOpt.get();
        }

        //Calculate totalPrice of the order
        BigDecimal totalPrice = cartItemList.stream()
                .map(CartItem::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        //Create the order
        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.CONFIRMED);
        order.setTotalAmount(totalPrice);
        List<OrderItem> orderItems = cartItemList.stream()
                .map(item -> new OrderItem(
                        null,
                        item.getProduct(),
                        item.getQuantity(),
                        item.getPrice(),
                        order

                )).collect(toList());
        order.setOrderItems(orderItems);
        Order orderi = orderRepository.save(order);
        //Clear the CartItem
        cService.clearCart(userId);

        return Optional.of(mapToOrderResponse(orderi));
    }

    private OrderResponse mapToOrderResponse(Order orderi) {
    return new OrderResponse(
            orderi.getId(),
            orderi.getTotalAmount(),
            orderi.getOrderItems().stream()
                    .map(orderitem->new OrderItemDto(
                            orderitem.getId(),
                            orderitem.getProduct().getId(),
                            orderitem.getQuantity(),
                            orderitem.getPrice(),
                            orderitem.getPrice().multiply(new BigDecimal(orderitem.getQuantity()))

                    )).toList(),
            orderi.getStatus(),
            orderi.getCreatedAt()
            );


    }
}
