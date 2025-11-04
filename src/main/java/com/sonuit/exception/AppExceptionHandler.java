package com.sonuit.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice  //to represent or make this class as a Global Exception Handler
public class AppExceptionHandler {
	@ExceptionHandler(value=CustomerNotFoundException.class)
	public ResponseEntity<ExceptionInfo> handleException(CustomerNotFoundException cnfe) {
		ExceptionInfo info = new ExceptionInfo();
		info.setCode("100XEF21");
		info.setMsg(cnfe.getMessage());
		info.setDate(LocalDateTime.now());
		return new ResponseEntity<>(info, HttpStatus.BAD_REQUEST); 
	}
}
