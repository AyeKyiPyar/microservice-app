package com.akps.demo.service;

import java.util.List;

import com.akps.demo.dto.CategoryDTO;
import com.akps.demo.request.ProductRequest;
import com.akps.demo.response.ProductResponse;

public interface ProductService {

	ProductResponse save(ProductRequest request);

	List<ProductResponse> findAll();

	ProductResponse findById(Integer id);

	ProductResponse update(Integer id, ProductRequest request);

	void delete(Integer id);

	List<CategoryDTO> getAllCategories();

}
