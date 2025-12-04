package com.fullstack.service;

import com.fullstack.entity.Product;

import java.util.List;
import java.util.Optional;

public interface IProductService {

    Product addProduct(Product product);

    Optional<Product> findById(long productId);

    List<Product> findAll();

    Product update(long productId, Product product);

    void deleteById(long productId);
}
