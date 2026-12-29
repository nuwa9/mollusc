package com.nuwa9.mollusc.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.nuwa9.mollusc.model.Product;
import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Transactional
public class ProductServiceIntegrationTest {

  @Autowired private ProductService productService;

  private Product product;

  @BeforeEach
  void beforeEach() {
    product = new Product();

    product.setSku(UUID.randomUUID());
    product.setName(UUID.randomUUID().toString().replace("-", ""));
    product.setDescription(UUID.randomUUID().toString().replace("-", ""));
    product.setPrice(BigDecimal.valueOf(ThreadLocalRandom.current().nextDouble(1, 10)));
    product.setStockQuantity(ThreadLocalRandom.current().nextInt(1, 10));
    product.setCategoryId(UUID.randomUUID());
  }

  @Test
  void findAllProducts_shouldReturnProducts() {
    Product otherProduct = new Product();

    otherProduct.setSku(UUID.randomUUID());
    otherProduct.setName(UUID.randomUUID().toString().replace("-", ""));
    otherProduct.setDescription(UUID.randomUUID().toString().replace("-", ""));
    otherProduct.setPrice(BigDecimal.valueOf(ThreadLocalRandom.current().nextDouble(1, 10)));
    otherProduct.setStockQuantity(ThreadLocalRandom.current().nextInt(1, 10));
    otherProduct.setCategoryId(UUID.randomUUID());

    productService.saveProduct(product);
    productService.saveProduct(otherProduct);

    List<Product> fetchedProducts = productService.findAll();
    assertThat(fetchedProducts.size()).isEqualTo(2);
  }

  @Test
  void findProductById_shouldReturnProduct() {
    UUID uuid = productService.saveProduct(product).getId();
    Optional<Product> fetchedProduct = productService.findById(uuid);

    fetchedProduct.ifPresent(presentProduct -> assertThat(product).isEqualTo(presentProduct));
  }

  @Test
  void findProductBySku_shouldReturnProduct() {
    Product savedProduct = productService.saveProduct(product);
    Optional<Product> fetchedProduct = productService.findBySku(product.getSku());

    fetchedProduct.ifPresent(presentProduct -> assertThat(savedProduct).isEqualTo(presentProduct));
  }

  @Test
  void findProductByName_shouldReturnProduct() {
    Product savedProduct = productService.saveProduct(product);
    Product fetchedProduct = productService.findByName(product.getName()).getFirst();

    assertThat(savedProduct).isEqualTo(fetchedProduct);
  }

  @Test
  void findProductByCategoryId_shouldReturnProduct() {
    Product savedProduct = productService.saveProduct(product);
    Product fetchedProduct = productService.findByCategoryId(product.getCategoryId()).getFirst();

    assertThat(savedProduct).isEqualTo(fetchedProduct);
  }
}
