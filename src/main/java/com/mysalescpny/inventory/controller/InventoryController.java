package com.mysalescpny.inventory.controller;

import com.mysalescpny.inventory.model.Product;
import com.mysalescpny.inventory.service.InventoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping
    public List<Product> getProducts() {
        return inventoryService.getAllProducts();
    }

    @GetMapping("/{name}")
    public Product getProduct(@PathVariable String name) {
        return inventoryService.getProductByName(name);
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return inventoryService.saveProduct(product);
    }

}
