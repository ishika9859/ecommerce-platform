package com.ecommerce.project.service;

import com.ecommerce.project.model.Category;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService{
    private Long nextId = 1L;       //used wrapper ->Long becoz when jackson converts json to object from request body ,
                                    //it temporarily assign categoryId to null , but primitive long/int cannot hold null only wrapper can hold it
    private List<Category> categories = new ArrayList<>();


    @Override
    public List<Category> getAllCategories() {
        return categories;
    }

    @Override
    public void createcategory(Category category) {
        category.setCategoryId(nextId++);
        categories.add(category);
    }

    @Override
    public String deleteCategory(Long categoryId) {
        Category category = categories.stream()
                .filter(c -> c.getCategoryId().equals(categoryId))
                .findFirst()//.orElse(null); -> not using this as we don't get control over the response and status code
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND , "Resource not found") );

        categories.remove(category);
        return "Category with categoryId: " + categoryId +" deleted successfully !!";
    }
}
