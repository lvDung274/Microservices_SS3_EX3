package com.example.product.models.dto.req;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ProductRequestDTO(
        @NotBlank(message = "Name must not be blank")
        String name,

        @NotNull(message = "Price must not be null")
        @Min(value = 1, message = "Price must be greater than or equal to 1")
        BigDecimal price,

        @NotNull(message = "Stock quantity must not be null")
        @Min(value = 0, message = "Stock quantity must not be negative")
        Integer stockQuantity
) {
}
