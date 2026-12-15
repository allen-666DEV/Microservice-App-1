package com.ecommerce.inventory.service;

import com.ecommerce.inventory.exception.HandleInventoryNotFound;
import com.ecommerce.inventory.model.Inventory;
import com.ecommerce.inventory.model.InventoryRequestDto;
import com.ecommerce.inventory.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public Inventory getInventoryByProductId(Long id){
        return inventoryRepository.findByProductId(id).orElseThrow(() -> new HandleInventoryNotFound("inventory doesn't exists for id :" + id));
    }

    public Inventory addInventory(InventoryRequestDto inventoryRequestDto){
        Inventory inventory = new Inventory();
        inventory.setProductId(inventoryRequestDto.getProductId());
        inventory.setQuantity(inventoryRequestDto.getQuantity());
        return inventoryRepository.save(inventory);
    }

    public List<Inventory> getAllInventory(){
        List<Inventory> list = inventoryRepository.findAll();
        if (list.isEmpty()){
            throw new HandleInventoryNotFound("No items in inventory");
        }
        return list;
    }

    public Inventory updateQuantity(Long id, Integer quantity){
        Inventory inventory = inventoryRepository.findByProductId(id).orElseThrow(() -> new HandleInventoryNotFound(("inventory doesn't exists for id :" + id)));
        inventory.setQuantity(quantity);
        return inventoryRepository.save(inventory);
    }
}
