package com.vc.ecom2.dto;

import java.util.List;

import org.springframework.data.domain.jaxb.SpringDataJaxb.OrderDto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class CustomerDto {
	
	@NotBlank(message="Customer name is required ")
	@Size(min=2, max=100, message="Customer name must be between 2 and 100 characters")
	private String customerName;
	
	@NotBlank(message="Email is required")
	@Email(message="Email must be a valid email address")
	@Size(max=150, message="Email must not exceed 150 characters")
	private String email;
	
	@NotNull(message="Phone number is required")
	@Min(value=6000000000L, message="Phone number must be a 10-digit mobile number")
	@Max(value=9999999999L, message="Phone number must be a 10-digit mobile number")
	private Long phoneNumber;
	
	
	private Boolean active;
	
	private List<OrderDto> orders;

}
