package com.kisanmart.app.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.kisanmart.app.dto.CategoryDto;
import com.kisanmart.app.model.Category;
import com.kisanmart.app.repository.CategoryRepository;
import com.kisanmart.app.service.CategoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

	private final CategoryRepository categoryRepository;

	@Override
	public CategoryDto save(CategoryDto dto) {

		Category category = new Category();

		BeanUtils.copyProperties(dto, category);

		category = categoryRepository.save(category);

		BeanUtils.copyProperties(category, dto);

		return dto;
	}

	@Override
	public List<CategoryDto> getAll() {

		return categoryRepository.findAll().stream().map(this::convert).collect(Collectors.toList());
	}

	@Override
	public CategoryDto getById(Long id) {

		return convert(categoryRepository.findById(id).orElseThrow());
	}

	@Override
	public CategoryDto update(Long id, CategoryDto dto) {

		Category category = categoryRepository.findById(id).orElseThrow();

		category.setCategoryName(dto.getCategoryName());

		categoryRepository.save(category);

		return convert(category);
	}

	@Override
	public void delete(Long id) {

		categoryRepository.deleteById(id);
	}

	private CategoryDto convert(Category category) {

		CategoryDto dto = new CategoryDto();

		BeanUtils.copyProperties(category, dto);

		return dto;
	}
}
