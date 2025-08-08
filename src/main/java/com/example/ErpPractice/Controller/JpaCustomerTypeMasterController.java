package com.example.ErpPractice.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.Entity.CustomerTypeMasterEntity;
import com.example.ErpPractice.Service.JpaCustomerTypeMasterService;

@RestController
public class JpaCustomerTypeMasterController {
	
	@Autowired
	JpaCustomerTypeMasterService jct;
	
	
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/getallcustomertypemasterjpa")
	public List<CustomerTypeMasterEntity> getAllCustomerTypeMaster()
	{
		return jct.getAllCustomerTypeMaster();
	}
	

}
