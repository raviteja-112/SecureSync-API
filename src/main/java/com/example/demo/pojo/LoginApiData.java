package com.example.demo.pojo;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class LoginApiData {
	
	@NotNull(message = "Email Required")
	private String email;
	
	@NotNull(message = "Password Required")
	@Size(min = 8,message = "Minimum 8 Characters")
	private String password;
	
	
}
