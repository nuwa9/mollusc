package com.nuwa9.mollusc.repository;

import com.nuwa9.mollusc.model.Product;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {

  Optional<Product> findBySku(UUID sku);

  List<Product> findByName(String name);

  List<Product> findByCategoryId(UUID id);
}
