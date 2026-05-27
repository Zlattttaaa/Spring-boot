package com.example.orders.repository;

import com.example.orders.model.Order;
import com.example.orders.model.Product;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class OrderRepository {

    private final List<Order> orders = new ArrayList<>();

    public OrderRepository() {

        List<Product> products = new ArrayList<>();

        products.add(new Product(1L, "Phone", 5000));

        Order order = new Order(
                1L,
                LocalDateTime.now(),
                5000,
                products
        );

        orders.add(order);
    }

    public Order getById(Long id) {

        for (Order order : orders) {

            if (order.getId().equals(id)) {
                return order;
            }
        }

        return null;
    }

    public List<Order> getAll() {
        return orders;
    }

    public void add(Order order) {
        orders.add(order);
    }
}