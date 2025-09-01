package com.example.demo.service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	@Value("${jwt.secret.key}")
	private String jwtSecretKey;
	
	private int JWT_TOKEN_VALIDITIY = 24 *60*60*1000;
	
	private Key GenerateSecurityKey() {
		return (Key) Keys.hmacShaKeyFor(jwtSecretKey.getBytes());
	}
	
	public String generateSecurityToken(User userdata) {
		Date tokenGeneratedTime = new Date();
		Date expiryDate = new Date(tokenGeneratedTime.getTime() + JWT_TOKEN_VALIDITIY);
		
		Map<String, Object> tokenData = new HashMap<String, Object>();
		
		tokenData.put("id",userdata.getId());
		tokenData.put("email",userdata.getEmail());
		tokenData.put("name", userdata.getName());
		
		
		String jwttoken = Jwts.builder()
				.claims().add(tokenData).and()
				.subject(userdata.getEmail())
				.issuedAt(tokenGeneratedTime)
				.expiration(expiryDate)
				.signWith(GenerateSecurityKey()).compact();
		
		return jwttoken;
	}
	
	public Claims getJwtClaims(String token) {
		SecretKey secretKey = new SecretKeySpec(jwtSecretKey.getBytes(), "HmacSHA256");
		
		Claims claims =  Jwts.parser()
		.verifyWith(secretKey)
		.build()
		.parseSignedClaims(token)
		.getPayload();
		
		return claims;
	}
	
	public boolean verifyJwtToken(String token) {
		Claims claims = getJwtClaims(token);
		boolean isVlaid = claims.getExpiration().after(new Date());
		return isVlaid;
	}
	
}
