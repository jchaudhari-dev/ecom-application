package com.ecom.app.service;

import com.ecom.app.exception.APIException;
import com.ecom.app.exception.ResourceNotFoundException;
import com.ecom.app.model.Category;
import com.ecom.app.payload.CategoryResponse;
import com.ecom.app.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService{

//  private List<Category> categories = new ArrayList<>();
    @Autowired
    private CategoryRepository categoryRepository;
//    private Long nextId;

    @Override
    public CategoryResponse getAllCategories() {
        List<Category> cat = categoryRepository.findAll();
        if(cat.isEmpty()){
            throw new APIException("There are no categories listed.");
        }
        return cat;
    }

    @Override
    public void createCategory(Category category) {
//        category.setCategoryId(nextId++);
        Category category1 = categoryRepository.findByCategoryName(category.getCategoryName());
        if(category1 != null){
            throw new APIException("Category with: "+category.getCategoryName()+" already exists.");
        }
        categoryRepository.save(category);
    }

    @Override
    public String deleteCategory(Long categoryId) {
        Optional<Category> categories = categoryRepository.findById(categoryId);
//        Category category= categories.stream().filter(c -> c.getCategoryId().equals(categoryId)).findFirst().orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource not found"));
        Category category = categories.orElseThrow(() -> new ResourceNotFoundException("Category","CategoryId",categoryId));
        categoryRepository.delete(category);
        return "Category with categoryId "+categoryId+" Removed successfully";
    }

    @Override
    public Category updateCategory(Category category, Long categoryId) {
        Optional<Category> categories = categoryRepository.findById(categoryId);
//      Optional<Category> optionalCategory= categories.stream().filter(c -> c.getCategoryId().equals(categoryId)).findFirst();
//        if(categories.isPresent()){
//            Category existingCategory = categories.get();
//            existingCategory.setCategoryName(category.getCategoryName());
//            return categoryRepository.save(existingCategory);
//        }
//        else{
//            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found");
//        }
        Category savedCategory = categories.orElseThrow(() -> new  ResourceNotFoundException("Category","CategoryId",categoryId));
        category.setCategoryId(categoryId);
        savedCategory = categoryRepository.save(category);
        return savedCategory;
    }
}
