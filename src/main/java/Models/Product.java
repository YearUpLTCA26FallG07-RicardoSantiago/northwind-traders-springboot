package Models;

import com.fasterxml.jackson.annotation.JsonTypeId;

import javax.annotation.processing.Generated;
import java.math.BigDecimal;

@Entity
@Table(name="products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="ProductID")
    private Long productId;

    private String productName;

    private Long categoryId;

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

    public void setProductId(int productId) {
        this.productId = (long) productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCategoryId() {
        return categoryId.toString();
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
