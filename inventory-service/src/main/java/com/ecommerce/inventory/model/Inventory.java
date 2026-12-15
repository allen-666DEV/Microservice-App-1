package com.ecommerce.inventory.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor

@Entity
@Table(name = "inventories")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull(message = "id is required")
    @Positive(message = "Id must be +ve")
    private Long productId;
    @NotNull(message = "quantity is required")
    @Positive(message = "quantity must be +ve")
    private Integer quantity;
}
