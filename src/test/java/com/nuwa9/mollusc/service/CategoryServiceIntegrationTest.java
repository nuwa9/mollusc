package com.nuwa9.mollusc.service;

import com.nuwa9.mollusc.model.Category;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
public class CategoryServiceIntegrationTest {

    @Autowired
    private CategoryService categoryService;

    private Category category;

    @BeforeEach
    void beforeEach() {
        category = new Category();
        category.setParentCategoryId(UUID.randomUUID());
        category.setName(UUID.randomUUID().toString().replace("-",""));
    }

    @Test
    void findAllCategories_shouldReturnCategories() {
        Category otherCategory = new Category();
        otherCategory.setParentCategoryId(UUID.randomUUID());
        otherCategory.setName(UUID.randomUUID().toString().replace("-",""));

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
        UUID parentUUID = categoryService.saveCategory(category).getId();

        Category firstChildCategory = new Category();
        Category secondChildCategory = new Category();

        firstChildCategory.setParentCategoryId(parentUUID);
        secondChildCategory.setParentCategoryId(parentUUID);
        categoryService.saveCategory(firstChildCategory);

        UUID secondChildUUID = categoryService.saveCategory(secondChildCategory).getId();
        Category grandChildCategory = new Category();

        grandChildCategory.setParentCategoryId(secondChildUUID);
        grandChildCategory.setName(UUID.randomUUID().toString().replace("-",""));
        categoryService.saveCategory(grandChildCategory);

        List<Category> fetchedChildren = categoryService.findByParentCategoryId(parentUUID);
        List<Category> fetchedGrandChildren = categoryService.findByParentCategoryId(secondChildUUID);

        assertThat(fetchedChildren.size()).isEqualTo(2);
        assertThat(fetchedGrandChildren.getFirst().getName()).isEqualTo(grandChildCategory.getName());
    }
}
