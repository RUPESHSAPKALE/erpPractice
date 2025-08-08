package com.example.ErpPractice.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.Entity.ColourMasterEntity;
import com.example.ErpPractice.Service.JpaColourMasterService;

@RestController
public class JpaColourMasterController {
	
	@Autowired
	JpaColourMasterService jmc;

	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/getallcolourmasterjpa")
	public List<ColourMasterEntity> getAllColourMaster()
	{
		return jmc.getAllColourMaster();
	}
	

}
