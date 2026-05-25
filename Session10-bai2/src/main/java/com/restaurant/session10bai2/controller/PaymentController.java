package com.restaurant.session10bai2.controller;

import com.restaurant.session10bai2.dto.PaymentRequestDTO;
import com.restaurant.session10bai2.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/pay")
    public ResponseEntity<?> pay(@Valid @RequestBody PaymentRequestDTO request) {

        return ResponseEntity.ok(paymentService.pay(request));
    }
}