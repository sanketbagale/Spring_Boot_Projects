package com.example.demo.registerService;



import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.registerDao.RegisterRepository;
import com.example.demo.registerDto.RegisterRequest;
import com.example.demo.registerUser.RegisterUser;


@Service
public class RegisterService {

   
	@Autowired	
	RegisterRepository  registerRepository;


   
	
	

	
	public RegisterUser registerUser(RegisterRequest registerRequest) {
		
		if(registerRepository.existsByEmail(registerRequest.getEmail())){
			throw new RuntimeException("Email already existed!");
		}
		
		RegisterUser rs=new RegisterUser();
		rs.setName(registerRequest.getName());
		rs.setEmail(registerRequest.getEmail());
	    rs.setPassword(registerRequest.getPassword());
		return registerRepository.save(rs);
		
		
		
	}
   
	public Optional<RegisterRequest> authentication(String email,String password){
		
		Optional<RegisterUser> maybe=registerRepository.findByEmail(email); 
		
		if(maybe.isPresent()) {
			RegisterUser register=maybe.get();
			if(matches(password,register.getPassword())) {
				return Optional.empty();
			}
		}
		return Optional.empty();
		
	}



	private boolean matches(String password, String password2) {
		
		return false;
	}

	public List<RegisterUser> getalldata() {
		
		return registerRepository.findAll();
	}
	 
}
