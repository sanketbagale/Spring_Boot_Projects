package com.example.demo.myservice;



import java.util.List;

import com.example.demo.entity.FinanceEntity;

public interface Myservice {
	
	public FinanceEntity adddata(FinanceEntity financeEntity);
	public List<FinanceEntity> getdata(); 
	public FinanceEntity updatedata(FinanceEntity financeEntity,int id);
	public String deletdata( int id);
	public FinanceEntity getamountBydate(int amount,String date);
	
	

}
