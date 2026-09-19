package com.akps.demo.service;

import java.util.List;


import com.akps.demo.request.CategoryRequest;
import com.akps.demo.response.CategoryResponse;

public interface CategoryService {

	CategoryResponse save(CategoryRequest request);

	List<CategoryResponse> findAll();

	CategoryResponse findById(Integer id);

	CategoryResponse update(Integer id, CategoryRequest request);

	void delete(Integer id);

}
