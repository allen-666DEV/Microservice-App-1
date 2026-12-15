package com.ecommerce.inventory.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class InventoryUpdateRequestDto {
    @NotNull(message = "quantity is required")
    @PositiveOrZero(message = "quantity must be +ve")
    private Integer quantity;
}
