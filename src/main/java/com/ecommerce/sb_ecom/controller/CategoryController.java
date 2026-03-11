package com.ecommerce.sb_ecom.controller;

//import java.util.ArrayList;
//import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.service.annotation.PutExchange;

import com.ecommerce.sb_ecom.config.AppConstants;
import com.ecommerce.sb_ecom.model.Category;
import com.ecommerce.sb_ecom.payload.CategoryDTO;
import com.ecommerce.sb_ecom.payload.CategoryResponse;
import com.ecommerce.sb_ecom.service.CategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class CategoryController {

	@Autowired
	private CategoryService categoryService;
	
//	@GetMapping("/echo")
////	public ResponseEntity<String>echoMessge(@RequestParam(name="message", defaultValue = "hello world!") String message)
//	public ResponseEntity<String>echoMessge(@RequestParam(name="message",required=false) String message)
//	{
//		return new ResponseEntity<>("Echoed message : "+message, HttpStatus.OK);
//	}
	
	
//	//this is the second option for injection like second option for autowiring
//	public CategoryController(CategoryService categoryService) {
//		super();
//		this.categoryService = categoryService;
//	}

//	@GetMapping("/public/categories")
	@RequestMapping(value= "/public/categories",method = RequestMethod.GET)
	public ResponseEntity <CategoryResponse> getAllCategories(
			@RequestParam(name="pageNumber", defaultValue = AppConstants.PAGE_NUMBER,required=false) Integer pageNumber,
			@RequestParam(name="pageSize",defaultValue = AppConstants.PAGE_SIZE,required=false) Integer pageSize,
			@RequestParam(name="sortBy",defaultValue=AppConstants.SORT_CATEGORIES_BY, required=false) String sortBy,
			@RequestParam(name="sortOrder",defaultValue=AppConstants.SORT_DIR, required=false) String sortOrder
			)
	{
		System.out.println("GET ALL CATEGORIES API HIT");
		CategoryResponse categoryResponse = categoryService.getAllCategories(pageNumber, pageSize,sortBy,sortOrder);
		return new ResponseEntity<>(categoryResponse,HttpStatus.OK);
	}
	
	@PostMapping("/admin/add/category")
//	@RequestMapping(value = "/admin/add/category", method=RequestMethod.POST)
	public ResponseEntity<CategoryDTO> addCategory(@Valid @RequestBody CategoryDTO categoryDTO) {
		
		CategoryDTO savedCategoryDTO = categoryService.addCategory(categoryDTO);
		return new ResponseEntity<>(savedCategoryDTO,HttpStatus.CREATED);
	}
	
	@DeleteMapping("/admin/delete/category/{categoryId}")
	public ResponseEntity<CategoryDTO> deleteCategory(@PathVariable Long categoryId) {
//		try {
		 CategoryDTO status= categoryService.deleteCategory(categoryId);
//		return new ResponseEntity<>(status, HttpStatus.OK);
//		return ResponseEntity.ok(status);
		return ResponseEntity.status(HttpStatus.OK).body(status);
//		}
//		catch(ResponseStatusException e) {
//			return new ResponseEntity<>(e.getReason(), e.getStatusCode());
//		}
	}
	
	@PutMapping("/admin/update/category/{categoryId}")
	public ResponseEntity<CategoryDTO> updateCategory(@RequestBody CategoryDTO categoryDTO, @PathVariable Long categoryId){
	//	try {
			CategoryDTO savedCategoryDTO = categoryService.updateCategory(categoryDTO, categoryId);
			return new ResponseEntity<>(savedCategoryDTO, HttpStatus.OK);
//		}catch(ResponseStatusException e) {
//			return new ResponseEntity<>(e.getReason(), e.getStatusCode());
//		}
	}
}
