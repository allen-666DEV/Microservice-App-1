package com.ecommerce.order_service.model;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class InventoryResponse {

    private Long id;
    private Long productId;
    private Integer quantity;
}
