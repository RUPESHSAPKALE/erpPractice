package com.example.ErpPractice.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.Entity.CountryMasterEntity;
import com.example.ErpPractice.Service.JpaCountryMasterService;

@RestController
public class JpaCountryMasterController {
	
	@Autowired
	JpaCountryMasterService jcm;
	
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/getallcountrymasterjpa")
	public List<CountryMasterEntity> getAllCountryMaster()
	{
		return jcm.getAllCountryMaster();
	}


}
