package com.josamtechie.api.controller;

import com.josamtechie.api.model.Order;
import com.josamtechie.api.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController
{
    private OrderService service;

    public OrderController(OrderService service)
    {
        this.service = service;
    }

    @PostMapping
    public Order saveOrder(@RequestBody Order order)
    {
        return service.saveOrder(order);
    }

    @GetMapping
    public List<Order> getOrders()
    {
        return service.getOrders();
    }

    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable int id)
    {
        return service.getOrderById(id);
    }
}
