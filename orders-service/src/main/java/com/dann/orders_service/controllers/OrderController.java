package com.dann.orders_service.controllers;

import com.dann.orders_service.services.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.dann.orders_service.model.dto.OrderRequest;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    @ResponseStatus(code = HttpStatus.CREATED)
    public String placeOrder(@RequestBody OrderRequest request) {
        this.orderService.placeOrder(request);
        return "Order placed successfully!";
    }
}