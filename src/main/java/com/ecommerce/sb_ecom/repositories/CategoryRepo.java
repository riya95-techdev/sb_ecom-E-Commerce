package com.ecommerce.sb_ecom.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.sb_ecom.model.Category;

public interface CategoryRepo extends JpaRepository<Category, Long> {

	Category findByCategoryName(String categoryName);
	
}
