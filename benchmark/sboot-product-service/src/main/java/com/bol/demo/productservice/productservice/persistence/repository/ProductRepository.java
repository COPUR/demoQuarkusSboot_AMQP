package com.bol.demo.productservice.productservice.persistence.repository;

import com.bol.demo.productservice.productservice.persistence.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {

}
