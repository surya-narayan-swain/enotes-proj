package com.surya.service;

import java.util.List;

import com.surya.entity.Category;

public interface CategoryService {
	
	public Boolean saveCategory(Category category);
	public List<Category> getAllCategory();
	

}