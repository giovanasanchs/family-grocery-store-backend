package com.project.family_grocery_store_backend.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SaleDTO {

    @NotNull(message = "Subtotal cannot be null")
    @PositiveOrZero(message = "Subtotal must be zero or greater")
    private Double subtotal;

    @NotNull(message = "Total cannot be null")
    @Positive(message = "Total must be greater than zero")
    private Double total;

    @NotNull(message = "Amount received is required")
    @PositiveOrZero(message = "Amount received must be zero or greater")
    private Double amountReceived;

    @NotNull(message = "Change amount is required")
    @PositiveOrZero(message = "Change amount must be zero or greater")
    private Double changeAmount;

    @NotNull(message = "Sale date is required")
    private LocalDateTime saleDate;

    @NotNull(message = "Payment method ID is required")
    @Positive(message = "Payment method ID must be positive")
    private Long paymentMethodId;

    @NotEmpty(message = "The sale must contain at least one item")
    private List<SaleItemDTO> items;

}
