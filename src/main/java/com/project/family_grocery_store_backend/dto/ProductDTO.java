package com.project.family_grocery_store_backend.dto;

import com.project.family_grocery_store_backend.model.Category;
import com.project.family_grocery_store_backend.model.Product;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {

    private Long id;

    @NotBlank(message = "Product name is required")
    private String name;

    @NotBlank(message = "Barcode is required")
    @Size(min = 8, max = 13, message = "Barcode must be between 8 and 13 characters")
    private String barcode;

    @NotNull(message = "Purchase price is required")
    @Positive(message = "Purchase price must be positive")
    private Double purchasePrice;

    @NotNull(message = "Sale price is required")
    @Positive(message = "Sale price must be positive")
    private Double salePrice;

    @NotNull(message = "Stock quantity is required")
    @PositiveOrZero(message = "Stock cannot be negative")
    private Integer stockQuantity;

    @NotNull(message = "Category ID is required")
    private Long categoryId;

    private String categoryName;

    private Double profit;

    private Double totalValueInStock;

    private String registeredBy;

    public static ProductDTO fromEntity(Product product) {
        ProductDTO dto = new ProductDTO();
        dto.id = product.getId();
        dto.name = product.getName();
        dto.barcode = product.getBarcode();
        dto.purchasePrice = product.getPurchasePrice();
        dto.salePrice = product.getSalePrice();
        dto.profit = product.getProfit();
        dto.stockQuantity = product.getStockQuantity();
        dto.totalValueInStock = product.getTotalValueInStock();
        dto.registeredBy = product.getRegisteredBy();

        if (product.getCategory() != null) {
            dto.categoryId = product.getCategory().getId();
            dto.categoryName = product.getCategory().getName();
        }
        return dto;
    }

    public Product toEntity(Category category) {
        Product product = new Product();

        product.setId(id);
        product.setName(name);
        product.setBarcode(barcode);
        product.setPurchasePrice(purchasePrice);
        product.setSalePrice(salePrice);
        product.setProfit(profit);
        product.setStockQuantity(stockQuantity);
        product.setRegisteredBy(registeredBy);
        product.setCategory(category);

        return product;
    }
}