package com.ecommerce.inventory.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class InventoryRequestDto {

    @NotNull(message = "id is required")
    @PositiveOrZero(message = "id must be 0 or greater")
    private Long productId;
    @NotNull(message = "quantity is required")
    @PositiveOrZero(message = "quantity must be +ve")
    private Integer quantity;
}
