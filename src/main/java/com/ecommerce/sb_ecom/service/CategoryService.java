package com.ecommerce.sb_ecom.service;

import java.util.List;

import com.ecommerce.sb_ecom.model.Category;
import com.ecommerce.sb_ecom.payload.CategoryDTO;
import com.ecommerce.sb_ecom.payload.CategoryResponse;


public interface CategoryService {

	CategoryResponse getAllCategories(Integer pageNumber, Integer pageSize,String sortBy, String sortOrder);
	
	public CategoryDTO addCategory(CategoryDTO categoryDTO);
	
	public CategoryDTO deleteCategory(Long categoryId);
	
	public CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId);
}
