package com.FatecMania.Order.repositories;

import com.FatecMania.Order.entities.OrderItem;
import com.FatecMania.Order.entities.pk.OrderItemPK;
import org.springframework.data.jpa.repository.JpaRepository;

// @Repository , opcional pois a classe ja herda o JpaRepository
public interface OrderItemRepository extends JpaRepository<OrderItem, OrderItemPK> {


}
