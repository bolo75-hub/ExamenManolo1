package com.example.demo.service;

import java.util.List;
import com.example.demo.domain.Product;

public interface ProductService {

    Product getProduct(long id);

    Product saveProduct(Product product);

    List<Product> getAllProducts();

    void deleteProduct(Long id);
}