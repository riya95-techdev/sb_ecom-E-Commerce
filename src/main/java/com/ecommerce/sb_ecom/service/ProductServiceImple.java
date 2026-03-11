package com.ecommerce.sb_ecom.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ecommerce.sb_ecom.exceptions.APIException;
import com.ecommerce.sb_ecom.exceptions.ResourceNotFoundException;
import com.ecommerce.sb_ecom.model.Category;
import com.ecommerce.sb_ecom.model.Product;
import com.ecommerce.sb_ecom.payload.ProductDTO;
import com.ecommerce.sb_ecom.payload.ProductResponse;
import com.ecommerce.sb_ecom.repositories.CategoryRepo;
import com.ecommerce.sb_ecom.repositories.ProductRepository;

@Service
public class ProductServiceImple implements ProductServiceInterface {

	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private CategoryRepo categoryRepository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private FileServiceImpl fileService;
	
	@Value("${project.image}")
	private String path;

	@Override
	public ProductDTO addProduct(Long categoryId, ProductDTO productDTO) {
		
		Category category = categoryRepository.findById(categoryId)
				.orElseThrow(()->
				new ResourceNotFoundException("Category","categoryId",categoryId));
		
		boolean isProductNotPresent = true;
		
		
		List<Product> products = category.getProducts();
//		for(int i =0; i<products.size();i++) {
//			if(products.get(i).getProductName().equals(productDTO)) {
//				isProductNotPresent = false;
//				break;
//			}
//		}
		for(Product value : products) {
			if(value.getProductName().equals(productDTO.getProductName())) {
				isProductNotPresent = false;
				break;
			}
		}
		
		if(isProductNotPresent) {
		Product product = modelMapper.map(productDTO, Product.class);
		product.setCategory(category);
		double specialPrice = product.getPrice()
				-(product.getDiscount()*0.01)*product.getPrice();
		product.setSpecialPrice(specialPrice);
		
		product.setImage("default.png");
		
		Product savedProduct = productRepository.save(product);
		
		
		return modelMapper.map(savedProduct, ProductDTO.class);
	}
	else {
		throw new APIException("product already exist");
	}
	}
	
	
	@Override
	public ProductResponse getAllProducts(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {
		
		Sort sortByAndOrder = sortOrder.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageDetails = PageRequest.of(pageNumber, pageSize, sortByAndOrder);
        Page<Product> pageProducts = productRepository.findAll(pageDetails);
		
//		List<Product> products = productRepository.findAll();
        List<Product> products = pageProducts.getContent();
        List<ProductDTO> productDTOs= products.stream()
												.map(product->modelMapper.map(product, ProductDTO.class))
												.collect(Collectors.toList());
		
		if(products.isEmpty()) {
			throw new APIException("No products exixt");
		}
		ProductResponse productResponse = new ProductResponse();
		productResponse.setContent(productDTOs);
		productResponse.setPageNumber(pageProducts.getNumber());
        productResponse.setPageSize(pageProducts.getSize());
        productResponse.setTotalElements(pageProducts.getTotalElements());
        productResponse.setTotalPages(pageProducts.getTotalPages());
        productResponse.setLastPage(pageProducts.isLast());
		return productResponse;
	}

	@Override
	public ProductResponse getProductsByCategory(Long categoryId, Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {
		  Category category = categoryRepository.findById(categoryId)
		.orElseThrow(()->new ResourceNotFoundException("Category","categoryId",categoryId));
		
		  Sort sortByAndOrder = sortOrder.equalsIgnoreCase("asc")
	                ? Sort.by(sortBy).ascending()
	                : Sort.by(sortBy).descending();

	        Pageable pageDetails = PageRequest.of(pageNumber, pageSize, sortByAndOrder);
	        Page<Product> pageProducts = productRepository.findByCategoryOrderByPriceAsc(category,pageDetails);

	        List<Product> products = pageProducts.getContent();
//		  List<Product> products = productRepository.findByCategoryOrderByPriceAsc(category);
		
		  List<ProductDTO> productDTOs= products.stream()
					.map(product->modelMapper.map(product, ProductDTO.class))
					.collect(Collectors.toList());
		  
		  if(products.isEmpty()) {
			  throw new APIException(category.getCategoryName()+ "category does not have any request");
		  }
		  
		  ProductResponse productResponse = new ProductResponse();
		  productResponse.setContent(productDTOs);
		  productResponse.setContent(productDTOs);
		  productResponse.setPageNumber(pageProducts.getNumber());
	      productResponse.setPageSize(pageProducts.getSize());
	      productResponse.setTotalElements(pageProducts.getTotalElements());
	      productResponse.setTotalPages(pageProducts.getTotalPages());
	      productResponse.setLastPage(pageProducts.isLast());

		  return productResponse;
		
	}

	@Override
	public ProductResponse searchProductsByKeyword(String keyword,  Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {			
				  
				  Sort sortByAndOrder = sortOrder.equalsIgnoreCase("asc")
						  	? Sort.by(sortBy).ascending()
						  	: Sort.by(sortBy).descending();

			      Pageable pageDetails = PageRequest.of(pageNumber, pageSize, sortByAndOrder);
			      Page<Product> pageProducts = productRepository.findByProductNameLikeIgnoreCase("%"+keyword+"%",pageDetails);

		
//		List<Product> products = productRepository.findByProductNameLikeIgnoreCase("%"+keyword+"%");
				
				  List<Product> products = pageProducts.getContent();
				  List<ProductDTO> productDTOs= products.stream()
							.map(product->modelMapper.map(product, ProductDTO.class))
							.collect(Collectors.toList());
				  
				  if(products.isEmpty()) {
					  throw new APIException("Products not found with keyword : " + keyword);
				  }
				  
				  ProductResponse productResponse = new ProductResponse();
				  productResponse.setContent(productDTOs);
				  productResponse.setContent(productDTOs);
				  productResponse.setPageNumber(pageProducts.getNumber());
			      productResponse.setPageSize(pageProducts.getSize());
			      productResponse.setTotalElements(pageProducts.getTotalElements());
			      productResponse.setTotalPages(pageProducts.getTotalPages());
			      productResponse.setLastPage(pageProducts.isLast());
		return productResponse;
	}

	@Override
	public ProductDTO updateProduct(Long productId, ProductDTO productDTO) {
		
		Product product = modelMapper.map(productDTO, Product.class);
		//Get the existing product from DB
		Product productFromDb= productRepository
								.findById(productId)
								.orElseThrow(()->new ResourceNotFoundException("Product","productId",productId));
		//Update the product info with the one in request body
		productFromDb.setProductName(product.getProductName());
		productFromDb.setDescription(product.getDescription());
//		productFromDb.setImage(product.getImage());
		productFromDb.setQuantity(product.getQuantity());
		productFromDb.setPrice(product.getPrice());
		productFromDb.setDiscount(product.getDiscount());
		
		double specialPrice = product.getPrice()
		        - (product.getDiscount() * 0.01) * product.getPrice();
		productFromDb.setSpecialPrice(specialPrice);
		
		Product savedProduct = productRepository.save(productFromDb);
		//save to database
		return modelMapper.map(savedProduct,ProductDTO.class);
	}

	@Override
	public ProductDTO deletedProduct(Long productId) {
		Product product = productRepository.findById(productId)
											.orElseThrow(()->new ResourceNotFoundException("Product","productId",productId));
		productRepository.delete(product);
		return modelMapper.map(product, ProductDTO.class);
	}

	@Override
	public ProductDTO updateProductImage(Long productId, MultipartFile image) throws IOException {
		
		//get the product from db
		Product productFromDb = productRepository.findById(productId)
											.orElseThrow(()->new ResourceNotFoundException("Product","productId",productId));
		//upload image to server
		//get the file name of uploaded image
		String path = "/images";
		String fileName = fileService.uploadImage(path,image);
		
		//updating the new file name to the product
		productFromDb.setImage(fileName);
		
		//save updated product
		Product updatedProduct= productRepository.save(productFromDb);
		
		//return DTO after mapping product to DTO
		return modelMapper.map(updatedProduct, ProductDTO.class);
	}

//	public String uploadImage(String path, MultipartFile file) throws IOException {
//		//file names of current/original file
//		String originalFileName = file.getOriginalFilename();
//		
//		//generate a unique file name
//		String randomId = UUID.randomUUID().toString();
//		// math.jpg ->> 1234  ---->>>> 1234.jpg
//		String fileName = randomId.concat(originalFileName.substring(originalFileName.lastIndexOf('.')));
//		String filePath = path + File.separator +fileName;
//		
//		//check if path exist and create
//		File folder = new File(path);
//		if(!folder.exists())
//			folder.mkdir();
//		
//		//upload to server
//		Files.copy(file.getInputStream(), Paths.get(filePath));
//		
//		//returning file name
//		return fileName;
//	}
		
	
}
