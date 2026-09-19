package com.akps.demo.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.akps.demo.dto.CategoryDTO;

@FeignClient(name = "category-service", url = "http://localhost:8081/api/categories")
public interface CategoryClient {
	
	@GetMapping("/{id}")
    CategoryDTO getCategoryById(@PathVariable Integer id);
	
	@GetMapping("/api/categories")
	List<CategoryDTO> getAllCategories();

}
