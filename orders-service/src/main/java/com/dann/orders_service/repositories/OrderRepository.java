package com.dann.orders_service.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dann.orders_service.model.entities.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}