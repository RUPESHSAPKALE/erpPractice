package com.example.ErpPractice.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.Entity.ColourMasterEntity;
import com.example.ErpPractice.Entity.UnitMasterEntity;
import com.example.ErpPractice.Service.JpaColourMasterService;
import com.example.ErpPractice.Service.JpaUnitMasterService;

@RestController
public class JpaUnitMasterController {
	
	@Autowired
	JpaUnitMasterService jum;

	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/getallunitmasterjpa")
	public List<UnitMasterEntity> getAllUnitMaster()
	{
		return jum.getAllUnitMaster();
	}


}
