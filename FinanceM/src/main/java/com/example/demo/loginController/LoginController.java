package com.example.demo.loginController;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.logindto.LoginRequest;
import com.example.demo.registerDto.RegisterRequest;
import com.example.demo.registerService.RegisterService;
import com.example.demo.registerUser.RegisterUser;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class LoginController {
	@Autowired
	RegisterService registerservice;
	
	
	
	@PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        Optional<RegisterRequest> maybe = registerservice.authentication(req.getEmail(), req.getPassword());
        if (maybe.isPresent()) {
            RegisterRequest user = maybe.get();
            user.setPassword(null); // never return password
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }
    }

}
