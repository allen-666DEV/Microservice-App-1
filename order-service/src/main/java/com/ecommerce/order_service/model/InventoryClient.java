package com.ecommerce.order_service.model;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "inventory-service",
        url = "http://localhost:8083")
public interface InventoryClient {

    @GetMapping("/inventory/{productId}")
    public InventoryResponse getInventoryProductById(@PathVariable Long productId);

    @PutMapping("/inventory/{productId}")
    public void updateInventory(@RequestBody InventoryUpdateReq inventoryUpdateReq, @PathVariable Long productId);
}
