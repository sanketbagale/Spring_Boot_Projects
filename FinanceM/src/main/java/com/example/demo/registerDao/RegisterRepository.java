package com.example.demo.registerDao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.registerUser.RegisterUser;

public interface RegisterRepository extends JpaRepository<RegisterUser,Integer>   {
	boolean existsByEmail(String email);
	public Optional<RegisterUser> findByEmail(String email);
}
