package com.example.demo.service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.demo.entity.User;
import com.example.demo.pojo.ForgotPasswordApiData;
import com.example.demo.pojo.LoginApiData;
import com.example.demo.pojo.ResetPasswordApiData;
import com.example.demo.pojo.SignUpApiData;
import com.example.demo.repositories.UserRepositories;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AuthService {


	@Autowired
	public UserRepositories userRepositories;

	@Autowired
	public EmailService emailService;
	
	@Autowired
	public JwtService jwtService;

	public PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

	Logger logger = LoggerFactory.getLogger(AuthService.class);
	
	public User handleCreateAccount(SignUpApiData data) throws Exception {
		Optional<User> dbdataOptional = userRepositories.findByEmail(data.getEmail());

		if (dbdataOptional.isEmpty()) {
			User user = new User();
			user.setName(data.getName());
			user.setEmail(data.getEmail());
			user.setPassword(passwordEncoder.encode(data.getPassword()));
			user.setMobile(data.getMobile());

			User dbUser = userRepositories.save(user);
			logger.info("Account created successfully : {}",user.getEmail());

			return dbUser;
		} else {
			logger.error("Account creation failed :{} ",data.getEmail());
			throw new Exception("User already exist.Please Login");
		}

	}

	public Map<String, Object> handleLogin(LoginApiData data) throws Exception {

		Optional<User> dbResponseOptional = userRepositories.findByEmail(data.getEmail());
		if (dbResponseOptional.isEmpty()) {
			throw new Exception("Email is not registered with us,Please sign up");
		} else {
			User dbUser = dbResponseOptional.get();
			boolean isMatching = passwordEncoder.matches(data.getPassword(), dbUser.getPassword());
			if (isMatching) {
				String jwtTokenString = jwtService.generateSecurityToken(dbUser);
				Map<String, Object> resMap = new HashMap<String, Object>();
				resMap.put("user", dbUser);
				resMap.put("token", jwtTokenString);
				return resMap;
			} else {
				throw new Exception("Password is wrong!!");
			}
		}
	}

	public void handleForgotPassword(ForgotPasswordApiData data) throws Exception {
		Optional<User> dbResponse = userRepositories.findByEmail(data.getEmail());
		if (dbResponse.isEmpty()) {
			throw new Exception("Email is not registerd with us! Please signup");
		} else {
			// System.out.println(dbResponse.get());
			String passwordRestKey = UUID.randomUUID().toString();
			System.out.println(passwordRestKey);
			User dbUser = dbResponse.get();
			dbUser.setPasswordResetKey(passwordRestKey);
			// System.out.println(dbUser);
			userRepositories.save(dbUser);
			String htmlString = "hi " + dbUser.getName() + "" + "Password Reset link " + ""
					+ "<a href = http://localhost:8080/reset-password-id?LinkId=" + dbUser.getPasswordResetKey() + ""
					+ "/>";
			// emailService.sendHtmlEmail("test@gmail.com", dbUser.getEmail(), "Password
			// Reset", htmlString);
			;
		}
	}

	public void handleResetPassword(ResetPasswordApiData data) throws Exception {
		Optional<User> dbResponse = userRepositories.findByPasswordResetKey(data.getPasswordResetKey());
		if (dbResponse.isEmpty()) {
			throw new Exception("Could'nt process reset password Request");
		} else {
			if (data.getPassword().equals(data.getConformPassword())) {
				User dbUser = dbResponse.get();
				dbUser.setPassword(passwordEncoder.encode(data.getPassword()));
				dbUser.setPasswordResetKey(null);
				userRepositories.save(dbUser);
			} else {
				throw new Exception("Passwords do not match try again!");
			}

		}
	}

}
