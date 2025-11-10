package com.mysalescpny.inventory.service;

import com.mysalescpny.inventory.model.Product;
import com.mysalescpny.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {

    private final ProductRepository productRepository;

    public InventoryService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductByName(String name) {
        return productRepository.findByNameIgnoreCase(name).orElse(null);
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }
}
