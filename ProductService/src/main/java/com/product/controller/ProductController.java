package com.product.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.product.entity.Product;
import com.product.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public Product create(@RequestBody Product p) {
        return service.save(p);
    }

    @GetMapping("/{id}")
    public Product get(@PathVariable Long id) {
        return service.get(id);
    }

    @GetMapping
    public List<Product> getAll() {
        return service.getAll();
    }
}