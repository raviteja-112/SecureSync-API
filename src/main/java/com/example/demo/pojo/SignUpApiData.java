package com.example.demo.pojo;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SignUpApiData {
	
	@NotNull(message = "Name Required ")
	@Size(min = 2,message = "Min. 2 Characters")
	private String name;
	
	@NotNull(message = "Email Required")
	//@Pattern(regexp = "",message = "Invalid Email Id")
	private String email;
	
	@NotNull(message = "Password Required")
	@Size(min = 8,message = "Min. 8 characters")
	private String password;
	
	@NotNull(message = "Mobile Required")
	@Size(min = 10,message = "Minimum 10 numbers")
	private String mobile;
	
}
