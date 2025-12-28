package com.example.demo.controller;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.SummaryRequestDTO;
import com.example.demo.dto.SummaryResponseDTO;
import com.example.demo.service.FileProcessingService;
import com.example.demo.service.ValidatorService;


@RestController
@RequestMapping("/api")
public class FileProcessingController {
	
	private static final Logger logger = LoggerFactory.getLogger(FileProcessingController.class);
	
	@Autowired
	private ValidatorService validator;
	
	@Autowired
	private FileProcessingService fileProcessingService;
	
	@GetMapping("/")
	public ResponseEntity<String> testMethod(){
		logger.info("Inside test method");
		return new ResponseEntity<String>("hello",HttpStatus.OK);
	}
	
	@PostMapping("/getSummary")
	public ResponseEntity<SummaryResponseDTO> getSummary(@RequestBody SummaryRequestDTO request){
		logger.info("Inside getSummary method");
		logger.debug(request.getPath());
		Path path = Paths.get(request.getPath());
		validator.isPathValid(path);
		SummaryResponseDTO res = new SummaryResponseDTO();
		try {
			res = fileProcessingService.proccessFiles(path);
			res.setMessage("success");
		} catch (IOException e) {
			logger.error("IOException in getSummary : "+e.getMessage());
			res.setMessage("Error");
			return new ResponseEntity<SummaryResponseDTO>(res,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		logger.info("exiting getSummary method");
		return new ResponseEntity<SummaryResponseDTO>(res,HttpStatus.OK);
	}
}
