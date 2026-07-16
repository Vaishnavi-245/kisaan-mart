package com.kisanmart.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kisanmart.app.dto.ReviewRequestDto;
import com.kisanmart.app.dto.ReviewResponseDto;
import com.kisanmart.app.service.ReviewService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ReviewController {

	private final ReviewService reviewService;

	@PostMapping
	public ReviewRequestDto save(@RequestBody ReviewRequestDto dto) {

		return reviewService.save(dto);
	}

	@GetMapping("/product/{productId}")
	public List<ReviewResponseDto> getReviews(@PathVariable Long productId) {

		return reviewService.getProductReviews(productId);
	}
}
