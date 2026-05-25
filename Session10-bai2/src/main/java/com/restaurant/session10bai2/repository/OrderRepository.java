package com.restaurant.session10bai2.repository;

import com.restaurant.session10bai2.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}