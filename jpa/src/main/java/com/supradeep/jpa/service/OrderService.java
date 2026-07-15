package com.supradeep.jpa.service;

import com.supradeep.jpa.dto.CreateOrderDto;
import com.supradeep.jpa.dto.OrderDto;
import com.supradeep.jpa.dto.UserDto;
import com.supradeep.jpa.entities.Order;
import com.supradeep.jpa.entities.User;
import com.supradeep.jpa.repository.OrderRepository;
import com.supradeep.jpa.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public OrderDto createOrder(Long userId, CreateOrderDto createOrderDto) {
        User user = userRepository.findById(userId).orElseThrow();
        Order order = new Order();
        order.setUser(user);
        order.setProductName(createOrderDto.getProductName());

        Order savedOrder = orderRepository.save(order);
        return new OrderDto(savedOrder.getId(), savedOrder.getProductName(), new UserDto(savedOrder.getUser().getId(), savedOrder.getUser().getName(), savedOrder.getUser().getEmail()));
    }

    public List<OrderDto> getOrdersByUserId(Long userId) {
        List<Order> orders = orderRepository.findByUserId(userId);
        List<OrderDto> orderDtos = new ArrayList<>();
        for (Order order : orders) {
            orderDtos.add(new OrderDto(order.getId(), order.getProductName(), new UserDto(order.getUser().getId(), order.getUser().getName(), order.getUser().getEmail())));
        }
        return orderDtos;
    }
}
