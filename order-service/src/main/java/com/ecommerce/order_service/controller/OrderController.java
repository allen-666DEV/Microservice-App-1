package com.ecommerce.order_service.controller;

import com.ecommerce.order_service.model.Orders;
import com.ecommerce.order_service.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/orders")
    public ResponseEntity<List<Orders>> findAll(){
        return ResponseEntity.ok(orderService.findAll());
    }

    @PostMapping("/orders")
    public ResponseEntity<Orders> saveOrder(@RequestBody Orders order){
        return ResponseEntity.ok(orderService.saveOrder(order));
    }

    @GetMapping("/orders/{productId}")
    public ResponseEntity<Orders> getById(@PathVariable("productId") Long id){
        return ResponseEntity.ok(orderService.getById(id));
    }

    @PatchMapping("/orders/{productId}")
    public ResponseEntity<Orders> cancelOrder(@PathVariable("productId") Long id){
        return ResponseEntity.ok(orderService.CancelOrder(id));
    }
}
