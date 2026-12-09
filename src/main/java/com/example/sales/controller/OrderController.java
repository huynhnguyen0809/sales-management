package com.example.sales.controller;

import com.example.sales.entity.Order;
import com.example.sales.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public List<Order> getAll() {
        return orderService.getAllOrders();
    }

    @PostMapping
    public Order create(@RequestParam String customerName,
                        @RequestParam Long productId,
                        @RequestParam Integer quantity) {
        return orderService.createOrder(customerName, productId, quantity);
    }
}
