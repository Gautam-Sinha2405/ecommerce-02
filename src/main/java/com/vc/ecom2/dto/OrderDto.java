package com.vc.ecom2.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.vc.ecom2.constants.OrderStatus;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class OrderDto {
	
		@JsonProperty(access=JsonProperty.Access.READ_ONLY)
	 	private Long orderId;
		
		@NotBlank(message="Order description is required")
		@Size(max=255, message="Order description must not exceed 255 characters")
	    private String orderDescription;
        
		//optional: pre-persist sets PENDING if not sent 
	    private OrderStatus orderStatus;
	    
	    @JsonProperty(access=JsonProperty.Access.READ_ONLY)
	    @JsonFormat(pattern="dd-MM-yyyy HH:mm:ss")
	    private LocalDateTime orderDate;
	    
	    @NotNull(message="Customer details are required")
	    @Valid 
	    private CustomerDto customer;


}
