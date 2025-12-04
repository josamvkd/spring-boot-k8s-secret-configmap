package com.josamtechie.api.service;

import com.josamtechie.api.dao.OrderRepository;
import com.josamtechie.api.model.Order;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService
{
    private OrderRepository repository;

    public OrderService(OrderRepository repository)
    {
        this.repository = repository;
    }

    public Order saveOrder(Order order)
    {
        return repository.save(order);
    }

    public List<Order> getOrders()
    {
        return repository.findAll();
    }

    public Order getOrderById(int id)
    {
        return repository.findById(id).get();
    }
}
