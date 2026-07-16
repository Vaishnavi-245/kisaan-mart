package com.kisanmart.app.service;

import java.util.List;

import com.kisanmart.app.dto.CategoryDto;

public interface CategoryService {

	CategoryDto save(CategoryDto dto);

	CategoryDto update(Long id, CategoryDto dto);

	void delete(Long id);

	CategoryDto getById(Long id);

	List<CategoryDto> getAll();
}
