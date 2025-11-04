package com.sonuit.exception;

public class CustomerNotFoundException extends RuntimeException {
	public CustomerNotFoundException() {
		
	}
	public CustomerNotFoundException(String msg) {
		super(msg);
	}
}
