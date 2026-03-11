package com.ecommerce.sb_ecom.service;

import java.io.IOException;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ecommerce.sb_ecom.model.Product;
import com.ecommerce.sb_ecom.payload.ProductDTO;
import com.ecommerce.sb_ecom.payload.ProductResponse;

@Service
public interface ProductServiceInterface {

	ProductDTO addProduct(Long categoryID, ProductDTO productDTO);
	ProductResponse getAllProducts(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);
	ProductResponse getProductsByCategory(Long categoryId, Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);
	ProductResponse searchProductsByKeyword(String keyword, Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);
	ProductDTO updateProduct(Long productId, ProductDTO productDTO);
	ProductDTO deletedProduct(Long productId);
	ProductDTO updateProductImage(Long productId, MultipartFile image) throws IOException;
	
}
