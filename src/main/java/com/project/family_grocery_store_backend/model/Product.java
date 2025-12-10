package com.project.family_grocery_store_backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import lombok.*;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Product name is required")
    private String name;

    @NotBlank(message = "Barcode is required")
    private String barcode;

    @NotNull(message = "Purchase price is required")
    @Positive(message = "Purchase price must be greater than zero")
    private Double purchasePrice;

    @NotNull(message = "Sale price is required")
    @Positive(message = "Sale price must be greater than zero")
    private Double salePrice;

    @NotNull(message = "Profit is required")
    @PositiveOrZero(message = "Profit cannot be negative")
    private Double profit;

    @NotNull(message = "Stock quantity is required")
    @PositiveOrZero(message = "Stock must be zero or greater")
    private Integer stockQuantity;

    @Future(message = "Expiration date must be a future date")
    private LocalDate expirationDate;
    private LocalDate createdAt;
    private LocalDate updatedAt;

    private String registeredBy;

    @NotNull(message = "Category is required")
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDate.now();
        this.updatedAt = LocalDate.now();
        if(salePrice != null && purchasePrice != null) {
            this.profit = salePrice - purchasePrice;
        }
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = LocalDate.now();
        if(salePrice != null && purchasePrice != null) {
            this.profit = salePrice - purchasePrice;
        }
    }

    public Double getTotalValueInStock() {
        if (purchasePrice != null && stockQuantity != null) {
            return purchasePrice * stockQuantity;
        }
        return 0.0;
    }

}
