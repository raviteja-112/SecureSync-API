package com.example.demo.pojo;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ResetPasswordApiData {
	@NotNull(message = "Password key is required!")
	private String passwordResetKey;
	
	@NotNull(message = "Password missing!!")
	@Size(min = 8,message = "Min. 8 characters")
	private String password;
	
	
	@NotNull(message = "Password is missing !!")
	@Size(min = 8,message = "Min. 8 characters")
	private String conformPassword;
	
	

}
