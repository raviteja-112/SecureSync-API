package com.example.demo.pojo;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ForgotPasswordApiData {
	
	@NotNull(message = "Email Required")
	private String email;
}
