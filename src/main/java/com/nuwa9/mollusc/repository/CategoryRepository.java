package com.nuwa9.mollusc.repository;

import com.nuwa9.mollusc.model.Category;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, UUID> {

  List<Category> findByName(String name);

  List<Category> findByParentCategoryId(UUID parentCategoryId);
}
