package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.User;
import java.util.Optional;
import java.util.List;



public interface UserRepositories extends JpaRepository<User, Integer> {

	Optional<User> findByEmail(String email);
	
	Optional<User> findByPasswordResetKey(String passwordResetKey); 
	
}
