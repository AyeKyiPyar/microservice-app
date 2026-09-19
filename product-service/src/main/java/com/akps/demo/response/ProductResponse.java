package com.akps.demo.response;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.akps.demo.dto.CategoryDTO;
import com.akps.demo.model.Product;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductResponse {

	private Integer id;
	
	private String name;
	
	private String description;
	
	private Double price;
	
	private Integer quantity;
	
	private LocalDateTime createdAt;

	private LocalDateTime updatedAt;
	
	private CategoryDTO category;
}
