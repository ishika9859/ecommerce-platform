package com.ecommerce.project.service;

import com.ecommerce.project.exceptions.APIException;
import com.ecommerce.project.exceptions.ResourceNotFoundException;
import com.ecommerce.project.model.Category;
import com.ecommerce.project.payload.CategoryDTO;
import com.ecommerce.project.payload.CategoryResponse;
import com.ecommerce.project.repositories.CategoryRepository;
import org.h2.result.SortOrder;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService{
//    private List<Category> categories = new ArrayList<>();
//    private Long nextId = 1L;       //used wrapper ->Long becoz when jackson converts json to object from request body ,
                                    //it temporarily assign categoryId to null , but primitive long/int cannot hold null only wrapper can hold it
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public CategoryResponse getAllCategories(Integer pageNumber , Integer pageSize , String sortBy , String sortOrder) {
        Sort sortByAndOrder = sortOrder.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageDetails = PageRequest.of(pageNumber , pageSize , sortByAndOrder);
        Page<Category> categoryPage = categoryRepository.findAll(pageDetails);
        List<Category> categories = categoryPage.getContent();

        if(categories.isEmpty())
            throw new APIException("There is no category created till now !!");

        List<CategoryDTO> categoryDTOs = categories.stream()
                .map(category -> modelMapper.map(category , CategoryDTO.class))
                .toList();

        CategoryResponse categoryResponse = new CategoryResponse();
        categoryResponse.setContent(categoryDTOs);
        categoryResponse.setPageNumber(categoryPage.getNumber());
        categoryResponse.setPageSize(categoryPage.getSize());
        categoryResponse.setPageNumber(categoryPage.getNumber());
        categoryResponse.setTotalElements(categoryPage.getTotalElements());
        categoryResponse.setTotalPages(categoryPage.getTotalPages());
        categoryResponse.setLastPage(categoryPage.isLast());

        return categoryResponse;
    }

    @Override
    public CategoryDTO createcategory(CategoryDTO categoryDTO) {
        Category category = modelMapper.map(categoryDTO , Category.class);
        if(categoryRepository.existsByCategoryName(category.getCategoryName() ) )
                throw new APIException("Category with categoryName: " +category.getCategoryName()+" already exists!!!");

        Category savedCategory = categoryRepository.save(category);
        return modelMapper.map(savedCategory , CategoryDTO.class);
    }

    @Override
    public CategoryDTO deleteCategory(Long categoryId) {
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
        return modelMapper.map(existingCategory , CategoryDTO.class);

    }

    @Override
    public CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId) {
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

        Category category = modelMapper.map(categoryDTO , Category.class);
        if(categoryRepository.existsByCategoryName(category.getCategoryName() ) )
            throw new APIException("Category with categoryName: " +category.getCategoryName()+" already exists!!!");

        Optional<Category> optionalCategory= categoryRepository.findById(categoryId);
        Category existingCategory = optionalCategory
//                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND , "Category not found"));
                .orElseThrow(()-> new ResourceNotFoundException("Category" , "categoryId" , categoryId));
        category.setCategoryId(categoryId);
        Category updatedCategory = categoryRepository.save(category);
        return modelMapper.map(updatedCategory, CategoryDTO.class);

    }
}
