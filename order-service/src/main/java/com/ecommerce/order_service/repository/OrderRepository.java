package com.ecommerce.order_service.repository;

import com.ecommerce.order_service.model.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Orders, Long> {
}
