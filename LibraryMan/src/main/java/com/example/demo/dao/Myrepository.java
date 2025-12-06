package com.example.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.UserLibrary;

public interface Myrepository extends JpaRepository<UserLibrary, Integer>{

} 
