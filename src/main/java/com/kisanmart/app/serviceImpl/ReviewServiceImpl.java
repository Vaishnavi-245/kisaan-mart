package com.kisanmart.app.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.kisanmart.app.dto.ReviewRequestDto;
import com.kisanmart.app.dto.ReviewResponseDto;
import com.kisanmart.app.model.Customer;
import com.kisanmart.app.model.Product;
import com.kisanmart.app.model.Review;
import com.kisanmart.app.repository.CustomerRepository;
import com.kisanmart.app.repository.ProductRepository;
import com.kisanmart.app.repository.ReviewRepository;
import com.kisanmart.app.service.ReviewService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

	private final ReviewRepository reviewRepository;
	private final CustomerRepository customerRepository;
	private final ProductRepository productRepository;

	@Override
	public ReviewRequestDto save(ReviewRequestDto dto) {
		Customer customer = customerRepository.findById(dto.getCustomerId())
				.orElseThrow(() -> new RuntimeException("Customer not found"));
		Product product = productRepository.findById(dto.getProductId())
				.orElseThrow(() -> new RuntimeException("Product not found"));

		Review review = new Review();
		review.setCustomer(customer);
		review.setProduct(product);
		review.setRating(dto.getRating());
		review.setComment(dto.getComment());
		review.setReviewDate(LocalDateTime.now());
		reviewRepository.save(review);
		return dto;
	}

	@Override
	public List<ReviewResponseDto> getProductReviews(Long productId) {
		return reviewRepository.findByProductId(productId).stream().map(review -> {
			ReviewResponseDto dto = new ReviewResponseDto();
			dto.setId(review.getId());
			dto.setRating(review.getRating());
			dto.setComment(review.getComment());
			dto.setReviewDate(review.getReviewDate());
			if (review.getCustomer() != null && review.getCustomer().getUser() != null) {
				dto.setCustomerName(review.getCustomer().getUser().getFullName());
			}
			return dto;
		}).collect(Collectors.toList());
	}
}
