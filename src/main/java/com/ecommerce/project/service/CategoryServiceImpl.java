package com.ecommerce.project.service;

import com.ecommerce.project.exceptions.APIException;
import com.ecommerce.project.exceptions.ResourceNotFoundException;
import com.ecommerce.project.model.Category;
import com.ecommerce.project.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService{
//    private List<Category> categories = new ArrayList<>();
//    private Long nextId = 1L;       //used wrapper ->Long becoz when jackson converts json to object from request body ,
                                    //it temporarily assign categoryId to null , but primitive long/int cannot hold null only wrapper can hold it
    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<Category> getAllCategories() {
        if(categoryRepository.findAll().isEmpty())
            throw new APIException("There is no category created till now !!");
        return categoryRepository.findAll();
    }

    @Override
    public void createcategory(Category category) {
        if(categoryRepository.existsByCategoryName(category.getCategoryName() ) )
                throw new APIException("Category with categoryName: " +category.getCategoryName()+" already exists!!!");
        categoryRepository.save(category);
    }

    @Override
    public String deleteCategory(Long categoryId) {
//        List<Category> categories = categoryRepository.findAll();
//        Category category = categories.stream()
//                .filter(c -> c.getCategoryId().equals(categoryId))
//                .findFirst()//.orElse(null); -> not using this as we don't get control over the response and status code
//                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND , "Resource not found") );
//
//        categoryRepository.delete(category);
//        return "Category with categoryId: " + categoryId +" deleted successfully !!";


        Category existingCategory = categoryRepository.findById(categoryId)
//                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND , "Category not found"));
                    .orElseThrow(()-> new ResourceNotFoundException("Category" , "categoryId" , categoryId));//customException
        categoryRepository.delete(existingCategory);
        return "Category with categoryId: " + categoryId +" deleted successfully !!";

    }

    @Override
    public Category updateCategory(Category category, Long categoryId) {
//        List<Category> categories = categoryRepository.findAll();
//        Optional<Category> optionalCategory = categories.stream()
//                .filter(c -> c.getCategoryId().equals(categoryId))
//                .findFirst();       //this is another way of doing this , it can be also done similar to delete API
//
//        if(optionalCategory.isPresent()){
//            Category existingCategory = optionalCategory.get();
//            existingCategory.setCategoryName(category.getCategoryName());
//            Category updatedCategory = categoryRepository.save(existingCategory);
//            return updatedCategory;
//        }
//        else{
//            throw new ResponseStatusException(HttpStatus.NOT_FOUND , "Category not found");
//        }

        if(categoryRepository.existsByCategoryName(category.getCategoryName() ) )
            throw new APIException("Category with categoryName: " +category.getCategoryName()+" already exists!!!");

        Optional<Category> optionalCategory= categoryRepository.findById(categoryId);
        Category existingCategory = optionalCategory
//                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND , "Category not found"));
                .orElseThrow(()-> new ResourceNotFoundException("Category" , "categoryId" , categoryId));
        category.setCategoryId(existingCategory.getCategoryId());
        Category updatedCategory = categoryRepository.save(category);
        return updatedCategory;

    }
}
