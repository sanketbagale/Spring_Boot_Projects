package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.FinanceEntity;
import com.example.demo.myservice.Myservice;



@RestController
@CrossOrigin(origins = "*")
public class Mycontroller {
    
	@Autowired
	Myservice myservice;
	
	@PostMapping("/adddata")
	public FinanceEntity adddata(@RequestBody FinanceEntity financeEntity) {
		return myservice.adddata(financeEntity);
	}
	
	@GetMapping("/getdata")
	public List<FinanceEntity> getdata(){
		return myservice.getdata();
	}
	
	@PutMapping("/update/{id}")
	public FinanceEntity updatedata(@RequestBody FinanceEntity financeEntity, @PathVariable("id") int id)
	{
		 return myservice.updatedata(financeEntity, id);
	}
	@DeleteMapping("/delet/{id}")
	public String deletdata( @PathVariable("id") int id) {
		return myservice.deletdata( id);
	}
}
