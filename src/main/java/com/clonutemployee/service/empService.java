package com.clonutemployee.service;

import java.util.List;
import com.clonutemployee.entities.empDtls;
import com.clonutemployee.repository.empRepository;

import org.springframework.beans.factory.annotation.Autowired;

public class empService {
	
	@Autowired
	empRepository empDtls;
 
	public List<empDtls> getEmpDtls() {
		return empDtls.findAll();
	}
}