
package com.klu.fsad.model.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

import com.klu.fsad.orders.entity.Order;
import com.klu.fsad.orders.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/add")
    public Order addOrder(@RequestBody Order order) {
        return orderService.addOrder(order);
    }

    @GetMapping("/{id}")
    public Optional<Order> getOrder(@PathVariable int id) {
        return orderService.getOrderById(id);
    }
}
