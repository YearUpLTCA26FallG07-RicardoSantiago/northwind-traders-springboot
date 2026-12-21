package com.pluralsight.northwind_traders_springboot.services;

import com.pluralsight.northwind_traders_springboot.models.Product;
import com.pluralsight.northwind_traders_springboot.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    private ProductService(ProductRepository productRepository) {

        this.productRepository = productRepository;
    }

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {

        return productRepository.findAll();
    }

    public Product getProductByID(Long id){

        return productRepository.findById(id).orElseThrow( () -> new RuntimeException("Product not found with id: " + id));
    }

    public Product updatePoduct (Long id, Product product) {

        Product currentProduct = getProductByID(id);

        currentProduct.setProductName(product.getProductName());
        currentProduct.setProductId(product.getProductId());
        currentProduct.setPrice(product.getPrice());

        return productRepository.save(currentProduct);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
