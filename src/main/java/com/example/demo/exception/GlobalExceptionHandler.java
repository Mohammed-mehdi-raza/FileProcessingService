package com.example.demo.exception;

import java.io.IOException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.dto.ErrorResponseDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponseDTO> handleGeneral(Exception e){
		ErrorResponseDTO error = new ErrorResponseDTO();
		error.setMessage(e.getMessage());
		return new ResponseEntity<ErrorResponseDTO>(error,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(UserDefinedException.class)
	public ResponseEntity<ErrorResponseDTO> handleUserDefinedException(UserDefinedException e){
		ErrorResponseDTO error = new ErrorResponseDTO();
		error.setMessage(e.getMessage());
		return new ResponseEntity<ErrorResponseDTO>(error,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(ValidationFailedException.class)
	public ResponseEntity<ErrorResponseDTO> handleValidationFailedException(ValidationFailedException e){
		ErrorResponseDTO error = new ErrorResponseDTO();
		error.setMessage(e.getMessage());
		return new ResponseEntity<ErrorResponseDTO>(error,HttpStatus.INTERNAL_SERVER_ERROR);
	}

}
