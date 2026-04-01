package com.mphasis.springjdbcapp.repository;

import java.util.List;

import com.mphasis.springjdbcapp.model.Product;

public interface ProductRepository {
    int save(Product product);
    Product findById(int id);
    List<Product> findAll();
    int update(Product product);
    int deleteById(int id);
    List<Product> findByName(String name);
}