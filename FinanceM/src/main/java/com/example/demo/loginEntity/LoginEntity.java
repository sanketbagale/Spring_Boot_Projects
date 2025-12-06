package com.example.demo.loginEntity;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class LoginEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int Loginid; 
    @Column(nullable = false, unique = true)
	private String email;
	@Column(nullable = false)
	private String Pass;
	
	
	public LoginEntity() {
		// TODO Auto-generated constructor stub
	}


	public LoginEntity(String email, String pass) {
		super();
		this.email = email;
		Pass = pass;
	}


	 
	
	public String getEmail() {
		return email;
	}

	
	public void setEmail(String email) {
		this.email = email;
	}


	public String getPass() {
		return Pass;
	}


	public void setPass(String pass) {
		Pass = pass;
	}


	@Override
	public String toString() {
		return "LoginEntity [email=" + email + ", Pass=" + Pass + "]";
	}
	
	
}
