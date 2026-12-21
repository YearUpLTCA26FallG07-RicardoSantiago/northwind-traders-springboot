package com.pluralsight.northwind_traders_springboot.models;


import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name="products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name="ProductID")
    private Long productId;

    @Column(name="ProductName")
    private String productName;

    @Column(name="CategoryID")
    private Long categoryId;

    @Column(name="UnitPrice")
    private BigDecimal price;

    public Product() {
    }
    public Product(Long productId, String productName, Long category, BigDecimal price) {
        this.productId = productId;
        this.productName = productName;
        this.categoryId = category;
        this.price = price;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
