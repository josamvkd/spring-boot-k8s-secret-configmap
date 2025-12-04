package com.josamtechie.api.dao;

import com.josamtechie.api.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,Integer>
{
}
