package com.kisanmart.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kisanmart.app.dto.CategoryDto;
import com.kisanmart.app.service.CategoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
@CrossOrigin("*")
public class CategoryController {

	private final CategoryService categoryService;

	@PostMapping
	public CategoryDto save(@RequestBody CategoryDto dto) {

		return categoryService.save(dto);
	}

	@GetMapping
	public List<CategoryDto> getAll() {

		return categoryService.getAll();
	}

	@GetMapping("/{id}")
	public CategoryDto getById(@PathVariable Long id) {

		return categoryService.getById(id);
	}

	@PutMapping("/{id}")
	public CategoryDto update(@PathVariable Long id, @RequestBody CategoryDto dto) {

		return categoryService.update(id, dto);
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {

		categoryService.delete(id);
	}
}
