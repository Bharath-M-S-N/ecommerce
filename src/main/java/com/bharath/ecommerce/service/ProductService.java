package com.bharath.ecommerce.service;

import com.bharath.ecommerce.model.Product;
import com.bharath.ecommerce.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo repo;

    public List<Product> getProducts() {
        return repo.findAll();
    }

    public Product getProductsById(int id) {
        return repo.findById(id).orElse(null);
    }
}
