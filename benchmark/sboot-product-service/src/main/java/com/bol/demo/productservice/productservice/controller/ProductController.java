package com.bol.demo.productservice.productservice.controller;

import com.bol.demo.productservice.productservice.persistence.entity.Product;
import com.bol.demo.productservice.productservice.persistence.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {


    @Autowired
    private ProductRepository productService;

    @GetMapping
    public List<Product> readAllProducts() {
        return productService.findAll();

    }


}
