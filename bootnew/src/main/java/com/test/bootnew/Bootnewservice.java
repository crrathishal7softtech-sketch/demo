package com.test.bootnew;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;



@Service
public class Bootnewservice {
	
	@Autowired
	Bootnewrepository repository;
	
//	Create
	public Boot insert(Boot boot) {
		return repository.save(boot);
	}
	
//	Read by id
	public Boot fetch(int id)
	{
		Optional<Boot> opt=repository.findById(id);
		
		if(opt.isPresent()) {
			return opt.get();		
		}
		else {
			return null;
		}
	}
	
//	Delete
	public String delete(int id)
	{
		Boot b=fetch(id);
		if(b!=null)
		{
			repository.delete(b);
			return "Product Deleted";
		}
		return "Product ID doesn't exist...";
	}
//	Update
	public String UpdateProductById(int id,String pname) {
		Boot b=fetch(id);
		if(b!=null){
			
			b.setPname(pname);
			repository.save(b);
			return "Product Updated...";
			
		}
		return "Id not Exist...";
	}
//	Read all
	public List<Boot> fetchall(){
		return repository.findAll();
		
	}
//	Read all by pname
	public List<Boot> fetchAllByPname(String pname){
		return repository.findByPname(pname);
	}
	
	
	
	
	

}
