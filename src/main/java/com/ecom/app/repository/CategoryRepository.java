package com.ecom.app.repository;

import com.ecom.app.model.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    Category findByCategoryName(@NotBlank(message = "Category Name should not be blank") @Size(min = 5, message = "Category size must be atleast 5 characters") String categoryName);
}
