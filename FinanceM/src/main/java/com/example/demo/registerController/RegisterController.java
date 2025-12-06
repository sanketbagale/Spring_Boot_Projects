package com.example.demo.registerController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.registerDto.RegisterRequest;
import com.example.demo.registerService.RegisterService;
import com.example.demo.registerUser.RegisterUser;

@RequestMapping("/api/register")
@RestController
@CrossOrigin(origins = "*")
public class RegisterController {
  
	@Autowired
	RegisterService registerservice;
	@PostMapping("/add")
	public ResponseEntity<?> addregister(@RequestBody RegisterRequest registerrequest){
		
		try {
		    
			RegisterUser saved=registerservice.registerUser(registerrequest);
			saved.setPassword(null);
			return ResponseEntity.ok(saved);
		}catch(RuntimeException e) {
           return ResponseEntity.badRequest().body(e.getMessage());			
		}
	}
	
	@GetMapping("/get")
	public List<RegisterUser> getdata(){
		return registerservice.getalldata();
	}
}
