package com.example.demo.exceptions;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ResponseStatusException;

import jakarta.mail.MessagingException;


@ControllerAdvice
public class GlobalExceptions {
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String, String>> handleExceptions(Exception ex){
		
		Map<String, String> resMap = new HashMap<String,String>();
		resMap.put("message", ex.getMessage());
		resMap.put("status", "failed");
		
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(resMap);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> handleapiException(MethodArgumentNotValidException ex){
		Map<String, String> errorsMap = new HashMap<>();
		
		ex.getBindingResult().getFieldErrors().forEach(error ->{
			errorsMap.put(error.getField(), error.getDefaultMessage());
		});
		
		Map<String, Object> responseMap = new HashMap<>();
		responseMap.put("message", "unable to proecess your request");
		responseMap.put("status", "failed");
		responseMap.put("errors", errorsMap);
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseMap);
	}
	
    @ExceptionHandler(MessagingException.class)
    public ResponseEntity<Map<String, Object>> handleMessagingException(MessagingException ex) {
        Map<String, Object> responseMap = new HashMap<>();
        responseMap.put("message", "Unable to process your request");
        responseMap.put("status", "failed");
        responseMap.put("error", ex.getMessage());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(responseMap);
    }
    
    
}

