package com.ecommerce.inventory.controller;

import com.ecommerce.inventory.model.Inventory;
import com.ecommerce.inventory.model.InventoryRequestDto;
import com.ecommerce.inventory.model.InventoryUpdateRequestDto;
import com.ecommerce.inventory.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping("/{productId}")
    public ResponseEntity<Inventory> findByProductId(@PathVariable Long productId){
        return ResponseEntity.ok(inventoryService.getInventoryByProductId(productId));
    }

    @PostMapping
    public ResponseEntity<Inventory> saveProduct(@Valid @RequestBody InventoryRequestDto inventoryRequestDto){
        return ResponseEntity.ok(inventoryService.addInventory(inventoryRequestDto));
    }

    @GetMapping
    public List<Inventory> getAllInventory(){
        return inventoryService.getAllInventory();
    }

    @PutMapping("/{productId}")
    public ResponseEntity<Inventory> updateQuantity(@PathVariable("productId") Long id,@Valid @RequestBody InventoryUpdateRequestDto dto){
        return ResponseEntity.ok(inventoryService.updateQuantity(id, dto.getQuantity()));
    }
}
