package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class FinanceEntity {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;
    private String date;
    private String discription;
    private double amount;
	
    public FinanceEntity() {
		// TODO Auto-generated constructor stub
	}

	public FinanceEntity(int id, String date, String discription, double amount) {
	
		this.id = id;
		this.date = date;
		this.discription = discription;
		this.amount = amount;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getDiscription() {
		return discription;
	}

	public void setDiscription(String discription) {
		this.discription = discription;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	@Override
	public String toString() {
		return "FinanceEntity [id=" + id + ", date=" + date + ", discription=" + discription + ", amount=" + amount
				+ "]";
	}
    
    
	
}
