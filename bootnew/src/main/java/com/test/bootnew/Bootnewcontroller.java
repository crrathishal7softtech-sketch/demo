package com.test.bootnew;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/boot")
public class Bootnewcontroller {
	
	@Autowired
    Bootnewservice service;
	
	@PostMapping("/save")
	public Boot save(@RequestBody Boot boot) {
		return service.insert(boot);
	}
	
	@GetMapping("/{id}")
	public Boot get(@PathVariable("id") int id)
	{
		return service.fetch(id);
	}
	
	@DeleteMapping("/delete")
	public String delete(@RequestParam int id)
	{
		return service.delete(id);
	}
	@PutMapping("/update") 
	public String update(@RequestParam int id,@RequestParam String pname) {
		return service.UpdateProductById(id, pname);
	}
	
	@GetMapping("/fetch")
	public List<Boot> getAll()
	{
		return service.fetchall();	
	}
	
	@GetMapping("/fetchbycity")
	public List<Boot> getAllProduct(@RequestParam String pname)
	{
		return service.fetchAllByPname(pname);
	}

}
