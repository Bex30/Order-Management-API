package com.FatecMania.Order.repositories;

import com.FatecMania.Order.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

// @Repository , opcional pois a classe ja herda o JpaRepository
public interface CategoryRepository extends JpaRepository<Category, Long> {


}
