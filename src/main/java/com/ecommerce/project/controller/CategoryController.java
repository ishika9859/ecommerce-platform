package com.ecommerce.project.controller;

import com.ecommerce.project.config.AppConstants;
import com.ecommerce.project.model.Category;
import com.ecommerce.project.payload.CategoryDTO;
import com.ecommerce.project.payload.CategoryResponse;
import com.ecommerce.project.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController {

//    private List<Category> categories = new ArrayList<>();
    @Autowired
    private CategoryService categoryService;

//    public CategoryController(CategoryService categoryService) {
//        this.categoryService = categoryService;
//    }

//    @GetMapping("/api/public/categories")
      @GetMapping("/public/categories")   //request mapping already set a url pattern that it starts wiht /api
//    @RequestMapping(value =" /public/categories", method = RequestMethod.GET) // another way of @Getmapping

    public ResponseEntity<CategoryResponse> getAllCategories(
              @RequestParam(name="pageNumber" , defaultValue = AppConstants.PAGE_NUMBER , required = false) Integer pageNumber,
              @RequestParam(name="pageSize" , defaultValue = AppConstants.PAGE_SIZE , required = false) Integer pageSize,
              @RequestParam(name="sortBy" , defaultValue = AppConstants.SORT_CATEGORIES_BY , required = false)String sortBy,
              @RequestParam(name="sortOrder" , defaultValue =AppConstants.SORT_DIR , required = false) String sortOrder
      ){
          CategoryResponse categoryResponse = categoryService.getAllCategories(pageNumber , pageSize , sortBy , sortOrder);
          return new ResponseEntity<>(categoryResponse , HttpStatus.OK);
    }

    @PostMapping("/admin/categories")
    public ResponseEntity<CategoryDTO> createCategory(@Valid @RequestBody CategoryDTO categoryDTO){//before calling createcategory , jackson converts json to object from request body
         CategoryDTO savedCategoryDTO = categoryService.createcategory(categoryDTO);
         return new ResponseEntity<>(savedCategoryDTO , HttpStatus.CREATED);
    }

    @DeleteMapping("/admin/categories/{categoryId}")
    public ResponseEntity<CategoryDTO> deleteCategory(@PathVariable Long categoryId){
//        try{
        CategoryDTO deletedCategoryDTO = categoryService.deleteCategory(categoryId);
            return new ResponseEntity<>(deletedCategoryDTO , HttpStatus.OK);
//            return ResponseEntity.ok(status);
//            return ResponseEntity.status(HttpStatus.OK).body(status);       //these all are same

//        }
//        catch(ResponseStatusException e){
//            return new ResponseEntity<>(e.getReason() , e.getStatusCode());
//        }

    }


    @PutMapping("/admin/categories/{categoryId}")
    public ResponseEntity<CategoryDTO> updateCategory(@Valid @RequestBody CategoryDTO categoryDTO , @PathVariable Long categoryId){
//        try{
        CategoryDTO updatedCategoryDTO = categoryService.updateCategory(categoryDTO , categoryId);
            return new ResponseEntity<>(updatedCategoryDTO, HttpStatus.OK);
//        }
//        catch(ResponseStatusException e){
//            return new ResponseEntity<>(e.getReason() , e.getStatusCode());
//        }
    }
}
