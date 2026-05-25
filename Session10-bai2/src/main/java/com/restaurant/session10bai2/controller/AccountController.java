package com.restaurant.session10bai2.controller;

import com.restaurant.session10bai2.dto.CreateAccountDTO;
import com.restaurant.session10bai2.entity.User;
import com.restaurant.session10bai2.entity.UserAccount;
import com.restaurant.session10bai2.repository.UserAccountRepository;
import com.restaurant.session10bai2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreateAccountDTO dto) {
        User user = userRepository.findById(dto.getUserId()).orElseThrow();

        UserAccount account = UserAccount.builder().user(user).balance(dto.getBalance()).build();

        return ResponseEntity.ok(accountRepository.save(account));
    }
}