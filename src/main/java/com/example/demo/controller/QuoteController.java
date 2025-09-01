package com.example.demo.controller;

import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.pojo.QuoteResponse;
import com.example.demo.service.QuoteService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class QuoteController {

	
	@Autowired
	private QuoteService quoteService;

	
	@GetMapping("/quotes")
	public ResponseEntity<HashMap<String, Object>> getQuotes(HttpServletRequest data) {
		System.out.println(data.getLocalAddr());
		QuoteResponse response =  quoteService.getAllQuotes();
		HashMap<String, Object> resMap = new HashMap<String, Object>();
		resMap.put("status", "success");
		resMap.put("response", response);
		return ResponseEntity.status(HttpStatus.OK).body(resMap);
		
	}

}
