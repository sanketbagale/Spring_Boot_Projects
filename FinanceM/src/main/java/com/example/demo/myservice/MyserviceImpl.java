package com.example.demo.myservice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.FinanceEntity;
import com.example.demo.repository.MyRepository;
@Service
public class MyserviceImpl implements Myservice{
    
	@Autowired
	MyRepository myrepository;
	
	@Override
	public FinanceEntity adddata(FinanceEntity financeEntity) {
	
		return myrepository.save(financeEntity);
	}

	@Override
	public List<FinanceEntity> getdata() {
		
		return myrepository.findAll();
	}

	

	@Override
	public FinanceEntity updatedata(FinanceEntity financeEntity, int id) {
		
		FinanceEntity  update=myrepository.findById(id).orElse(null);
		
		if(update !=null) {
			update.setDate(financeEntity.getDate());
			update.setAmount(financeEntity.getAmount());
			update.setDiscription(financeEntity.getDiscription());
			
			
		}
		return myrepository.save(update);
		
	}

	@Override
	public String deletdata( int id) {
		
		myrepository.deleteById(id);
		return "Data deleted successfully";
	}

	@Override
	public FinanceEntity getamountBydate(int amount, String date) {
		
		
		return null;
	}

}
