package com.restaurant.session10bai2.service;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateOrderDTO {

    @NotNull
    private Long userId;

    @NotNull
    @Min(1)
    private Double totalAmount;
}