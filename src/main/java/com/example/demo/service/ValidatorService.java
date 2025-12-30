package com.example.demo.service;

import java.nio.file.Files;
import java.nio.file.Path;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.demo.exception.ValidationFailedException;

@Service
public class ValidatorService {
	
	private static final Logger logger = LoggerFactory.getLogger(ValidatorService.class);
	
	public void isPathValid(Path path) {
		
		if(!Files.exists(path)) {
			logger.error("Path validation failed : Invalid path");
			throw new ValidationFailedException("Path does not exists.");
		}
		
		if(!Files.isDirectory(path)) {
			logger.error("Path validation failed : Not a directory");
			throw new ValidationFailedException("Path is not a directory");
		}
	}

}
