package com.example.demo.exception;

public class UserDefinedException extends RuntimeException{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -8398364301010897785L;

	public UserDefinedException(String message) {
		super(message);
	}

}
