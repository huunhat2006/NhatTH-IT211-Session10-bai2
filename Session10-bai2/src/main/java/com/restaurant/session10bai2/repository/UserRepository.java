package com.restaurant.session10bai2.repository;

import com.restaurant.session10bai2.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}