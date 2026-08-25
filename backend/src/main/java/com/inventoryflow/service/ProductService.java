package com.inventoryflow.service;

import com.inventoryflow.dto.ProductRequest;
import com.inventoryflow.entity.Product;
import com.inventoryflow.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository products;

    public ProductService(ProductRepository products) {
        this.products = products;
    }

    public List<Product> findAll() {
        return products.findAll();
    }

    public Product findById(Long id) {
        return products.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found."
                ));
    }

    public Product create(ProductRequest request) {
        Product product = new Product();
        return save(product, request);
    }

    public Product update(Long id, ProductRequest request) {
        return save(findById(id), request);
    }

    public void delete(Long id) {
        products.delete(findById(id));
    }

    private Product save(Product product, ProductRequest request) {
        product.setName(request.name().trim());
        product.setCategory(request.category().trim());
        product.setStock(request.stock());
        product.setPrice(request.price());

        return products.save(product);
    }
}