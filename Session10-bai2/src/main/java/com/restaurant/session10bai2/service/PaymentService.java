package com.restaurant.session10bai2.service;

import com.restaurant.session10bai2.dto.PaymentRequestDTO;
import jakarta.validation.Valid;

public interface PaymentService {
    public String pay(@Valid PaymentRequestDTO request);
}
