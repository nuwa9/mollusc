package com.nuwa9.mollusc.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.nuwa9.mollusc.model.Category;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Transactional
public class CategoryServiceIntegrationTest {

  @Autowired private CategoryService categoryService;

  private Category category;

  @BeforeEach
  void beforeEach() {
    category = new Category();
    category.setParentCategoryId(UUID.randomUUID());
    category.setName(UUID.randomUUID().toString().replace("-", ""));
  }

  @Test
  void findAllCategories_shouldReturnCategories() {
    Category otherCategory = new Category();
    otherCategory.setParentCategoryId(UUID.randomUUID());
    otherCategory.setName(UUID.randomUUID().toString().replace("-", ""));

    categoryService.saveCategory(category);
    categoryService.saveCategory(otherCategory);

    List<Category> fetchedCategories = categoryService.findAll();
    assertThat(fetchedCategories.size()).isEqualTo(2);
  }

  @Test
  void findCategoryById_shouldReturnCategory() {
    UUID uuid = categoryService.saveCategory(category).getId();
    Optional<Category> fetchedCategory = categoryService.findById(uuid);

    fetchedCategory.ifPresent(presentCategory -> {
      assertThat(presentCategory.getName()).isEqualTo(category.getName());
      assertThat(presentCategory.getParentCategoryId()).isEqualTo(category.getParentCategoryId());
    });
  }

  @Test
  void findCategoriesByParentCategoryId_shouldReturnCategories() {
    UUID parentUuid = categoryService.saveCategory(category).getId();

    Category firstChildCategory = new Category();
    Category secondChildCategory = new Category();

    firstChildCategory.setParentCategoryId(parentUuid);
    secondChildCategory.setParentCategoryId(parentUuid);
    categoryService.saveCategory(firstChildCategory);

    UUID secondChildUuid = categoryService.saveCategory(secondChildCategory).getId();
    Category grandChildCategory = new Category();

    grandChildCategory.setParentCategoryId(secondChildUuid);
    grandChildCategory.setName(UUID.randomUUID().toString().replace("-", ""));
    categoryService.saveCategory(grandChildCategory);

    List<Category> fetchedChildren = categoryService.findByParentCategoryId(parentUuid);
    List<Category> fetchedGrandChildren = categoryService.findByParentCategoryId(secondChildUuid);

    assertThat(fetchedChildren.size()).isEqualTo(2);
    assertThat(fetchedGrandChildren.getFirst().getName()).isEqualTo(grandChildCategory.getName());
  }

  @Test
  void findCategoryByName_shouldReturnCategory() {
    categoryService.saveCategory(category);
    List<Category> fetchedCategories = categoryService.findByName(category.getName());

    assertThat(fetchedCategories.size()).isEqualTo(1);
    assertThat(fetchedCategories.getFirst().getName()).isEqualTo(category.getName());
  }
}
