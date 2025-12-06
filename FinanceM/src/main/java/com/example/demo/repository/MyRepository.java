package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.FinanceEntity;

public interface MyRepository extends JpaRepository<FinanceEntity ,Integer> {

}
