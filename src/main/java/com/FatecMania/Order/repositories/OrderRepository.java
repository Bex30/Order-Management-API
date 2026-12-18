package com.FatecMania.Order.repositories;

import com.FatecMania.Order.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

// @Repository , opcional pois a classe ja herda o JpaRepository
public interface OrderRepository extends JpaRepository<Order, Long> {


}
