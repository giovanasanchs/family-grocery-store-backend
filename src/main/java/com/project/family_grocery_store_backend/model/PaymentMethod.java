package com.project.family_grocery_store_backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "payment_methods")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentMethod {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Payment method name is required")
    @Size(min = 2, message = "Payment method must have at least 2 characters")
    private String name;

    @Size(max = 255, message = "Description can have at most 255 characters")
    private String description;

}
