package com.kisanmart.app.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewResponseDto {

    private Long id;

    private String customerName;

    private Integer rating;

    private String comment;

    private LocalDateTime reviewDate;
}
