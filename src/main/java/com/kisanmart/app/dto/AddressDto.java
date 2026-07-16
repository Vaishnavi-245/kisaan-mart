package com.kisanmart.app.dto;

import lombok.Data;

@Data
public class AddressDto {

	private Long id;

	private String fullName;

	private String mobile;

	private String addressLine;

	private String city;

	private String state;

	private String pincode;

	private Long customerId;
}