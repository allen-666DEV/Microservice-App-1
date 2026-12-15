package com.ecommerce.order_service.service;

import com.ecommerce.order_service.repository.OrderRepository;
import com.ecommerce.order_service.model.InventoryClient;
import com.ecommerce.order_service.model.InventoryResponse;
import com.ecommerce.order_service.model.InventoryUpdateReq;
import com.ecommerce.order_service.model.Orders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private InventoryClient inventoryClient;

    @Autowired
    private OrderRepository orderRepository;

    public Orders saveOrder(Orders order){
        InventoryResponse inventoryResponse = inventoryClient.getInventoryProductById(order.getProductId());
        if (inventoryResponse.getQuantity()<order.getQuantity()){
            throw new RuntimeException("insufficient stock");
        }

        InventoryUpdateReq inventoryUpdateReq = new InventoryUpdateReq();
        Integer remainingStock = inventoryResponse.getQuantity()-order.getQuantity();
        inventoryUpdateReq.setQuantity(remainingStock);
        inventoryClient.updateInventory(inventoryUpdateReq, order.getProductId());

        order.setStatus("CREATED");
        return orderRepository.save(order);
    }

    public Orders getById(Long id){
        return orderRepository.findById(id).orElseThrow(() -> new RuntimeException("order not found with id :"+id));
    }

    public Orders CancelOrder(Long id){
        Orders order = getById(id);
        if ("CANCELLED".equals(order.getStatus())){
            throw new RuntimeException("Order already cancelled");
        }
        order.setStatus("CANCELLED");

        InventoryResponse inventoryResponse = inventoryClient.getInventoryProductById(order.getProductId());
        Integer totalStock = inventoryResponse.getQuantity() + order.getQuantity();
        InventoryUpdateReq inventoryUpdateReq = new InventoryUpdateReq();
        inventoryUpdateReq.setQuantity(totalStock);
        inventoryClient.updateInventory(inventoryUpdateReq, order.getProductId());
        return orderRepository.save(order);
    }

    public List<Orders> findAll(){
        return orderRepository.findAll();
    }
}
