package com.supradeep.jpa.service;

import com.supradeep.jpa.dto.CreateOrderDto;
import com.supradeep.jpa.dto.OrderDto;
import com.supradeep.jpa.dto.UserDto;
import com.supradeep.jpa.entities.Order;
import com.supradeep.jpa.entities.User;
import com.supradeep.jpa.exception.OrderAccessDeniedException;
import com.supradeep.jpa.exception.OrderNotFoundException;
import com.supradeep.jpa.exception.UserNotFoundException;
import com.supradeep.jpa.repository.OrderRepository;
import com.supradeep.jpa.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@AllArgsConstructor
@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    private User getLoggedInUser() {
        String email = Objects.requireNonNull(SecurityContextHolder.getContext()
                        .getAuthentication())
                .getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("No user found for the authenticated principal"));
    }

    @Transactional
    public OrderDto createOrder(CreateOrderDto dto) {
        User user = getLoggedInUser();

        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new ProductNotFoundException("No product with id " + dto.getProductId()));
        if (!product.isActive()) {
            throw new ProductInactiveException("Product is not available for ordering");
        }

        Order order = new Order();
        order.setUser(user);
        order.setProduct(product);
        order.setPriceAtPurchase(product.getPrice());

        Order saved = orderRepository.save(order);

        return map(saved);
    }

    public List<OrderDto> getMyOrders() {
        User user = getLoggedInUser();

        return orderRepository.findByUserId(user.getId())
                .stream()
                .map(this::map)
                .toList();
    }

    public OrderDto getMyOrder(Long id) {
        User user = getLoggedInUser();

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("No order with id " + id));

        if (!order.getUser().getId().equals(user.getId())) {
            throw new OrderAccessDeniedException("You do not have access to this order");
        }

        return map(order);
    }

    public List<OrderDto> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    public List<OrderDto> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId)
                .stream()
                .map(this::map)
                .toList();
    }

    public void deleteOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("No order with id " + id));
        orderRepository.delete(order);
    }

    private OrderDto map(Order order) {
        User u = order.getUser();
        Product p = order.getProduct();
        return new OrderDto(
                order.getId(),
                p.getId(),
                p.getName(),
                order.getPriceAtPurchase(),
                new UserDto(u.getId(), u.getName(), u.getEmail())
        );
    }
}