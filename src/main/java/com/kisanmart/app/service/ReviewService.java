package com.kisanmart.app.service;

import java.util.List;

import com.kisanmart.app.dto.ReviewRequestDto;
import com.kisanmart.app.dto.ReviewResponseDto;

public interface ReviewService {

	ReviewRequestDto save(ReviewRequestDto dto);

	List<ReviewResponseDto> getProductReviews(Long productId);
}