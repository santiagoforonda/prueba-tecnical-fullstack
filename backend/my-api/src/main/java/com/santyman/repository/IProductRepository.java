package com.santyman.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.santyman.entity.Product;


public interface IProductRepository extends JpaRepository<Product,Long> {
    

    List<Product> findAllByOrderByNameAsc();

    List<Product> findByNameContainingIgnoreCaseOrderByNameAsc(String name);

    List<Product> findByName(String name);
}
