package com.example.orders.controller;

import com.example.orders.model.Order;
import com.example.orders.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // отримати всі замовлення
    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepository.getAll();
    }

    // отримати замовлення по id
    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id) {
        return orderRepository.getById(id);
    }

    // додати замовлення
    @PostMapping
    public String addOrder(@RequestBody Order order) {
        orderRepository.add(order);
        return "Order added";
    }
}