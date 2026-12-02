package com.santyman.service;

import java.util.List;

import com.santyman.dto.ProductRequest;
import com.santyman.dto.ProductResponse;

public interface IProductService {
    
    List<ProductResponse> findAll(String name);

    ProductResponse findById(Long id);

    ProductResponse create(ProductRequest request);

    ProductResponse update(Long id,ProductRequest request);

    void delete(Long id);

}
