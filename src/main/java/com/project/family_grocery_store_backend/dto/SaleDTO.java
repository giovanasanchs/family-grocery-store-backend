package com.project.family_grocery_store_backend.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.List;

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

    public Double getSubtotal() { return subtotal; }
    public void setSubtotal(Double subtotal) { this.subtotal = subtotal; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public Double getAmountReceived() { return amountReceived; }
    public void setAmountReceived(Double amountReceived) { this.amountReceived = amountReceived; }

    public Double getChangeAmount() { return changeAmount; }
    public void setChangeAmount(Double changeAmount) { this.changeAmount = changeAmount; }

    public LocalDateTime getSaleDate() { return saleDate; }
    public void setSaleDate(LocalDateTime saleDate) { this.saleDate = saleDate; }

    public Long getPaymentMethodId() { return paymentMethodId; }
    public void setPaymentMethodId(Long paymentMethodId) { this.paymentMethodId = paymentMethodId; }

    public List<SaleItemDTO> getItems() { return items; }
    public void setItems(List<SaleItemDTO> items) { this.items = items; }
}
