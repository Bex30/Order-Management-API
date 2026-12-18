package com.FatecMania.Order.services;

import com.FatecMania.Order.entities.Category;
import com.FatecMania.Order.entities.Product;
import com.FatecMania.Order.repositories.CategoryRepository;

import com.FatecMania.Order.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public List<Product> findAll(){
        return repository.findAll();
    }

    public Product findById(Long id){
        Optional<Product> obj = repository.findById(id);
        return obj.get();
    }
}
