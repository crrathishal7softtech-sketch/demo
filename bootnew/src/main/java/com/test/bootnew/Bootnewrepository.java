package com.test.bootnew;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;



public interface Bootnewrepository extends JpaRepository<Boot,Integer> {
	
	@Query("select b from Boot b where pname = ?1")
	
	public List<Boot> findByPname(String pname);
	
}
