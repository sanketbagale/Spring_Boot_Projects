package com.example.demo.loginReposotory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.loginEntity.LoginEntity;

public interface LoginRepositoty extends JpaRepository<LoginEntity,Integer> {

}
