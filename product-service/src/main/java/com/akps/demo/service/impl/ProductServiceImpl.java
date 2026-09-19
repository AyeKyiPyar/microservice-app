package com.akps.demo.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.akps.demo.client.CategoryClient;
import com.akps.demo.dto.CategoryDTO;
import com.akps.demo.mapper.ProductMapper;
import com.akps.demo.model.Product;
import com.akps.demo.repository.ProductRepository;
import com.akps.demo.request.ProductRequest;
import com.akps.demo.response.ProductResponse;
import com.akps.demo.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private CategoryClient categoryClient;

	 @Override
	    public ProductResponse save(ProductRequest request) {

	        Product product = ProductMapper.toEntity(request);

	        Product savedProduct = productRepository.save(product);

	     // call category-service via Feign
	        CategoryDTO categoryDTO = categoryClient.getCategoryById(product.getCategoryId());


	        return ProductMapper.toResponse(savedProduct, categoryDTO);
	    }

	    // READ ALL
	    @Override
	    public List<ProductResponse> findAll() {

	        List<Product> products = productRepository.findAll();

	        return products.stream()
	                .map(product -> {

	                    CategoryDTO categoryDTO =
	                            categoryClient.getCategoryById(product.getCategoryId());

	                    return ProductMapper.toResponse(product, categoryDTO);
	                })
	                .toList();
	    }

	    // READ BY ID
	    @Override
	    public ProductResponse findById(Integer id) {

	        Product product = productRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
	        
	        // call category-service via Feign
	        CategoryDTO categoryDTO = categoryClient.getCategoryById(product.getCategoryId());


	        return ProductMapper.toResponse(product, categoryDTO);
	    }

	    // UPDATE
	    @Override
	    public ProductResponse update(Integer id, ProductRequest request) {

	        Product existingProduct = productRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

	        existingProduct.setName(request.getName());
	        existingProduct.setDescription(request.getDescription());
	        existingProduct.setPrice(request.getPrice());
	        existingProduct.setQuantity(request.getQuantity());

	        Product updatedProduct = productRepository.save(existingProduct);
	        
	        // call category-service via Feign
	        CategoryDTO categoryDTO = categoryClient.getCategoryById(updatedProduct.getCategoryId());

	        return ProductMapper.toResponse(updatedProduct, categoryDTO);
	    }

	    // DELETE
	    @Override
	    public void delete(Integer id) {

	        Product product = productRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

	        productRepository.delete(product);
	    }

		@Override
		public List<CategoryDTO> getAllCategories() {
			
			 return categoryClient.getAllCategories();
		}

}
