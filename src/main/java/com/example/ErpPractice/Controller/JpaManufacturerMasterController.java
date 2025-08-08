package com.example.ErpPractice.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.Entity.ManufacturerMasterEntity;
import com.example.ErpPractice.Service.JpaManufacturerMasterService;

@RestController
public class JpaManufacturerMasterController {
	
	@Autowired
	JpaManufacturerMasterService mfm;
	
	
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/getallmanufacturermasterjpa")
	public List<ManufacturerMasterEntity> getAllManufacturerMaster()
	{
		return mfm.getAllManufacturerMaster();
	}
	
	
	@CrossOrigin(origins = "http://localhost:3000")
	 @GetMapping("/getallmanufacturermasterjpaaa")
	    public List<ManufacturerMasterEntity> getAllManufacturerMasterr() {
	        return mfm.getAllManufacturerMaster1();
	    }

}
