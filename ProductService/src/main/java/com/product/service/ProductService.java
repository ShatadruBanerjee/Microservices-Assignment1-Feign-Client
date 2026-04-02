package com.product.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.product.entity.Product;
import com.product.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Product save(Product p) {
        return repo.save(p);
    }

    public Product get(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public List<Product> getAll() {
        return repo.findAll();
    }
}