package com.sonuit.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.sonuit.exception.CustomerNotFoundException;

@RestController
public class CustomerRestController {
	@GetMapping("/customer/{customerId}")
	public String getCustomerName(@PathVariable Integer customerId) throws Exception{
		if(customerId >= 100) {
			return "sonu";
		}
		else {
			throw new CustomerNotFoundException("Invalid Customer ID");
		}
	}
}
