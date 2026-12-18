package com.FatecMania.Order.repositories;


import com.FatecMania.Order.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

// @Repository , opcional pois a classe ja herda o JpaRepository
public interface ProductRepository extends JpaRepository<Product, Long> {


}
