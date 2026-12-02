package com.santyman.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.santyman.dto.ProductRequest;
import com.santyman.dto.ProductResponse;
import com.santyman.entity.Product;
import com.santyman.exception.ResourceNotFoundException;
import com.santyman.repository.IProductRepository;
import com.santyman.service.IProductService;

@Service
@Transactional 
public class ProductServiceImpl implements IProductService {

    private final IProductRepository repository;

    public ProductServiceImpl(IProductRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> findAll(String name) {
        List<Product> products;
        if(name == null || name.trim().isEmpty()){
            products=repository.findAllByOrderByNameAsc();
        }else{
            products=repository.findByNameContainingIgnoreCaseOrderByNameAsc(name.trim());
        }

        return products.stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse findById(Long id) {
        return toResponse(findProduct(id));
    }

    @Override
    public ProductResponse create(ProductRequest request) {
        Product product = new Product();
        copyRequest(request, product);
        return toResponse(repository.save(product));
    }

    @Override
    public ProductResponse update(Long id, ProductRequest request) {
        Product product = findProduct(id);
        copyRequest(request, product);
        return toResponse(repository.save(product));
    }

    @Override
    public void delete(Long id) {
        repository.delete(findProduct(id));
    }

    private Product findProduct(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontró el producto con id: " + id));
    }

    private void copyRequest(ProductRequest request, Product product) {
        product.setName(request.getName() == null ? null : request.getName().trim());
        product.setDescription(request.getDescripcion() == null ? null : request.getDescripcion().trim());
        product.setQuantity(request.getQuantity());
        product.setPrice(request.getPrice());
    }

    private ProductResponse toResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setQuantity(product.getQuantity());
        response.setPrice(product.getPrice());
        response.setCreatedAt(product.getCreatedAt());
        response.setUpdatedAt(product.getUpdatedAt());
        return response;
    }
    
}
