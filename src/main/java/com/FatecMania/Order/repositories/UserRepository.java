package com.FatecMania.Order.repositories;

import com.FatecMania.Order.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// @Repository , opcional pois a classe ja herda o JpaRepository
public interface UserRepository extends JpaRepository<User, Long> {


}
