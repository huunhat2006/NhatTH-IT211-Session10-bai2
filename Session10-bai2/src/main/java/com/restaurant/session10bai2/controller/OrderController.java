package com.restaurant.session10bai2.controller;

import com.restaurant.session10bai2.dto.CreateOrderDTO;
import com.restaurant.session10bai2.entity.Order;
import com.restaurant.session10bai2.entity.User;
import com.restaurant.session10bai2.repository.OrderRepository;
import com.restaurant.session10bai2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreateOrderDTO dto) {
        User user = userRepository.findById(dto.getUserId()).orElseThrow();

        Order order = Order.builder().user(user).totalAmount(dto.getTotalAmount()).status("PENDING").build();

        return ResponseEntity.ok(orderRepository.save(order));
    }
}