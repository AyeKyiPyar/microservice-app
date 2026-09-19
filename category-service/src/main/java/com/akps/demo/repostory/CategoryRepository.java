package com.akps.demo.repostory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.akps.demo.model.Category;

public interface CategoryRepository  extends JpaRepository<Category, Integer>{

}
