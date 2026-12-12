package com.bharath.ecommerce.controller;


import com.bharath.ecommerce.model.Product;
import com.bharath.ecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService service;

    @RequestMapping("/")
    public String home() {
        return "API is Checking..";
    }

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return service.getProducts();
    }


}
