package com.example.demo.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.service.FileUploadService;
import com.example.demo.service.JwtService;

import io.jsonwebtoken.Claims;

@RestController
public class FileUploadController {

	@Autowired
	private FileUploadService fileUploadService;
	
	@Autowired
	private JwtService jwtService;
	
	@PostMapping("/upload/images")
	public ResponseEntity<Map<String,Object>> uploadImages(@RequestHeader("Authorization") String jwtToken, @RequestParam("picture") MultipartFile file) throws Exception{
		
		if(jwtToken == null || jwtToken.startsWith("Bearer")) {
			throw new Exception("Not authorized to do ! Bearer token missing!");
		}
		
		jwtToken = jwtToken.substring(7);
		
		Boolean isTokenValid = jwtService.verifyJwtToken(jwtToken);
		
		Claims claims = jwtService.getJwtClaims(jwtToken);
		
		System.out.println(isTokenValid);
		System.out.println(claims.getId());
		
		fileUploadService.handleFileUpload(file);
		Map<String,Object> resMap = new HashMap<String, Object>();
		resMap.put("status", "success");
		resMap.put("message", "image uploaded successfully!");
		
		return ResponseEntity.status(HttpStatus.OK).body(resMap);
	}
	
    @PostMapping("/upload/pdf")
    public ResponseEntity<Map<String, Object>> uploadPdf(@RequestParam("pdf") MultipartFile file) throws Exception {
        Map<String, Object> response = new HashMap<>();
        
            fileUploadService.handlePdfUpload(file);
            response.put("status", "success");
            response.put("message", "PDF uploaded successfully!");
            return ResponseEntity.ok(response);

        
    }
	
	
}
