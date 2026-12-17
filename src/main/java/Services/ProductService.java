package Services;

import Models.Product;
import Repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private ProductRepository productRepository;

    private ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductByID(Long id){
        return productRepository.findById(id).orElseThrow( () -> new RuntimeException("Product not found with id: " + id));
    }
}
