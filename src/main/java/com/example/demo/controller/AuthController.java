package com.example.demo.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.entity.User;
import com.example.demo.pojo.ForgotPasswordApiData;
import com.example.demo.pojo.LoginApiData;
import com.example.demo.pojo.ResetPasswordApiData;
import com.example.demo.pojo.SignUpApiData;
import com.example.demo.service.AuthService;
import com.example.demo.service.EmailService;

import jakarta.validation.Valid;

@RestController
public class AuthController {

	@Autowired
	public AuthService authService;
	
	@Autowired
	public EmailService emailService;


	@GetMapping("/status")
	public ResponseEntity<Map<String, String>> test() {
		Map<String, String> resMap = new HashMap<String, String>();
		resMap.put("status", "success");

		return ResponseEntity.status(HttpStatus.OK).body(resMap);
	}

	@PostMapping("/create-account")
	public ResponseEntity<Map<String, Object>> signup(@Valid @RequestBody SignUpApiData data) throws Exception {

		User response = authService.handleCreateAccount(data);
		Map<String, Object> resMap = new HashMap<String, Object>();

		resMap.put("result", "success");
		resMap.put("User", response);
		return ResponseEntity.status(HttpStatus.OK).body(resMap);
	}

	@PostMapping("/login")
	public ResponseEntity<Map<String, Object>> login(@Valid @RequestBody LoginApiData data) throws Exception {

		Map<String, Object> user = authService.handleLogin(data);
		Map<String, Object> resMap = new HashMap<String, Object>();
		resMap.put("status", "success");
		resMap.put("User", user);
		HttpHeaders headers = new HttpHeaders();
		headers.add("Authorization",user.get("token").toString());
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(resMap);
	}

	@GetMapping("/sendMail")
	public Object sendEmail() throws Exception {
		emailService.sendPlainEmail("your-email@gmail.com", "recipient@example.com", "Test Subject",
				"Hello from Spring Boot!");
		String htmlString = "<h1> hello world </h1>"
				+ "<br/> <h1> thank you </h1>";

		emailService.sendHtmlEmail("your-email@gmail.com", "recipient@example.com", "Test Subject",htmlString);
		emailService.sendEmailTemplate("your-email@gmail.com", "recipient@example.com", "Test Subject","email");
		
		return ResponseEntity.ok("Email sent successfully");
	}
	
	@PostMapping("/forgot-password")
	public ResponseEntity<Map<String, String>> handleForgotPassword(@Valid @RequestBody ForgotPasswordApiData data) throws Exception{
		authService.handleForgotPassword(data);
		Map<String, String> resMap = new HashMap<String, String>();
		resMap.put("status", "success");
		resMap.put("message", "Email is sent ! check inbox and spam !!");
		return ResponseEntity.status(HttpStatus.OK).body(resMap);
	}
	
	@PostMapping("/reset-password")
	public ResponseEntity<Map<String,String>> handleResetPassword(@Valid @RequestBody ResetPasswordApiData data) throws Exception{
		
		authService.handleResetPassword(data);
		Map<String,String> resMap = new HashMap<String, String>();
		resMap.put("status", "success");
		resMap.put("message", "Password reset successful!");
		
		return ResponseEntity.status(HttpStatus.OK).body(resMap);
	}
	
	

}
