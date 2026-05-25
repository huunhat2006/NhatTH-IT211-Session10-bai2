package com.restaurant.session10bai2.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequestDTO {

    @NotNull
    private Long orderId;

    @NotNull
    private Long userId;

    @NotNull
    @Min(1)
    private Double amount;
}