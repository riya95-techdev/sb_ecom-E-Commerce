package com.ecommerce.sb_ecom.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.service.annotation.PutExchange;

import com.ecommerce.sb_ecom.config.AppConstants;
import com.ecommerce.sb_ecom.model.Product;
import com.ecommerce.sb_ecom.payload.ProductDTO;
import com.ecommerce.sb_ecom.payload.ProductResponse;
import com.ecommerce.sb_ecom.service.ProductServiceImple;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class ProductController {

	@Autowired
	private ProductServiceImple productService;
	
	@PostMapping("/admin/categories/{categoryId}/product")
	public ResponseEntity<ProductDTO> addProduct(@Valid @RequestBody ProductDTO productDTO,
												@PathVariable Long categoryId){
		
		ProductDTO savedProductDTO = productService.addProduct(categoryId, productDTO);
		return new ResponseEntity<>(savedProductDTO,HttpStatus.CREATED);
	}
	
	@GetMapping("public/products")
	public ResponseEntity<ProductResponse> getAllProducts(
			@RequestParam(name="pageNumber", defaultValue = AppConstants.PAGE_NUMBER, required = false)Integer pageNumber,
			@RequestParam(name="pageSize",defaultValue = AppConstants.PAGE_SIZE, required = false)Integer pageSize,
			@RequestParam(name="sortBy",defaultValue = AppConstants.SORT_PRODUCTS_BY, required = false)String sortBy,
			@RequestParam(name="sortByOrder",defaultValue = AppConstants.SORT_DIR, required = false)String sortOrder
			){
		ProductResponse productResponse =productService.getAllProducts(pageNumber, pageSize, sortBy, sortOrder);
		return new ResponseEntity<>(productResponse, HttpStatus.OK);
	}
	
	
	@GetMapping("/public/categories/{categoryId}/products")
	public ResponseEntity<ProductResponse> getProductsByCategory(@PathVariable Long categoryId,
			@RequestParam(name="pageNumber", defaultValue = AppConstants.PAGE_NUMBER, required = false)Integer pageNumber,
			@RequestParam(name="pageSize",defaultValue = AppConstants.PAGE_SIZE, required = false)Integer pageSize,
			@RequestParam(name="sortBy",defaultValue = AppConstants.SORT_PRODUCTS_BY, required = false)String sortBy,
			@RequestParam(name="sortByOrder",defaultValue = AppConstants.SORT_DIR, required = false)String sortOrder
){
		ProductResponse productResponse = productService.getProductsByCategory(categoryId,pageNumber, pageSize, sortBy, sortOrder);
		
		return new ResponseEntity<>(productResponse,HttpStatus.OK);
	}
	
	
	@GetMapping("public/products/keyword/{keyword}")
	public ResponseEntity<ProductResponse> getProductsByKeyword(@PathVariable String keyword,
			@RequestParam(name="pageNumber", defaultValue = AppConstants.PAGE_NUMBER, required = false)Integer pageNumber,
			@RequestParam(name="pageSize",defaultValue = AppConstants.PAGE_SIZE, required = false)Integer pageSize,
			@RequestParam(name="sortBy",defaultValue = AppConstants.SORT_PRODUCTS_BY, required = false)String sortBy,
			@RequestParam(name="sortByOrder",defaultValue = AppConstants.SORT_DIR, required = false)String sortOrder
){
		ProductResponse productResponse = productService.searchProductsByKeyword(keyword,pageNumber, pageSize, sortBy, sortOrder);
		return new ResponseEntity<>(productResponse, HttpStatus.FOUND);
	}
	
	@PutMapping("/admin/product/{productId}")
	public ResponseEntity<ProductDTO> updateProduct(@PathVariable Long productId,
													@Valid @RequestBody ProductDTO productDTO){
		
		ProductDTO updatedProductDTO = productService.updateProduct(productId,productDTO);
		return new ResponseEntity<>(updatedProductDTO,HttpStatus.OK);
	}
	
	@DeleteMapping("/admin/product/{productId}")
	public ResponseEntity<ProductDTO> deleteProduct(@PathVariable Long productId){
		ProductDTO deletedProduct = productService.deletedProduct(productId);
		
		return new ResponseEntity<>(deletedProduct, HttpStatus.OK);
	}
	
	@PutMapping("/products/{productId}/image")
	public ResponseEntity<ProductDTO> updateImage(@PathVariable Long productId, @RequestParam("image") MultipartFile image) throws IOException{
		ProductDTO updatedProductImage = productService.updateProductImage(productId,image);
		return new ResponseEntity<>(updatedProductImage, HttpStatus.OK);
	}
}
