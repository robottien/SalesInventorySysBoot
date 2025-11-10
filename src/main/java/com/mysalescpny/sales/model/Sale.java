package com.mysalescpny.sales.model;

import com.mysalescpny.inventory.model.Product;
import jakarta.persistence.*;

@Entity
@Table(name = "sales")
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Product product;

    private int quantity;

    public Sale(String laptop, int i, double v) {}

    public Sale(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Sale() {

    }

    public Long getId() { return id; }
    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }

    public double getTotal() {
        return product.getPrice() * quantity;
    }
}
