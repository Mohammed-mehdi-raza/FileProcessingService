package com.example.demo.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.stream.Stream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.demo.dto.SummaryResponseDTO;
import com.example.demo.exception.UserDefinedException;

@Service
public class FileProcessingService {
	
	private static final Logger logger = LoggerFactory.getLogger(FileProcessingService.class);
	
	private final Executor executor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
	
	public SummaryResponseDTO proccessFiles(Path path){
		logger.info("Inside FileProcessingService | proccessFiles");
		SummaryResponseDTO res = new SummaryResponseDTO();
		long count = 0;
		List<CompletableFuture<Long>> futures;
		try(Stream<Path> files = Files.walk(path)){
			futures = files.filter(Files::isRegularFile)
					.filter(p->p.toString().toLowerCase().endsWith(".txt"))
					.peek(p->System.out.println("After fiter:"+p))
					.map(file->CompletableFuture.supplyAsync(()->countLinesSafely(file),executor))
					.toList();
		} catch (IOException e) {
			logger.error("IOException in proccessFiles : "+e);
			throw new UserDefinedException(e.getMessage());
		}
		count = futures.stream().mapToLong(CompletableFuture::join).sum();
		res.setCount(count);
		logger.info("Exiting FileProcessingService | proccessFiles");
		return res;
	}
	
	private long countLinesSafely(Path filePath) {
		logger.info("Inside FileProcessingService | countLinesSafely");
		try(Stream<String> lines = Files.lines(filePath)){
			logger.info("Exiting FileProcessingService | proccessFiles");
			return lines.count();
		}catch(IOException e) {
			logger.error("IOException in countLines : "+e);
			throw new UserDefinedException(e.getMessage());
		}
	}
	
}
