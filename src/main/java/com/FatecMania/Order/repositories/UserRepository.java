package com.FatecMania.Order.repositories;

import com.FatecMania.Order.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {


}
