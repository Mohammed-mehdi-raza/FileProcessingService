package com.example.demo.exception;

public class ValidationFailedException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5773299150831699319L;
	
	public ValidationFailedException(String message) {
		super(message);
	}

}
