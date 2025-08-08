package com.example.ErpPractice.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.Entity.SupplierTypeMasterEntity;
import com.example.ErpPractice.Service.JpaSupplierTypeMasterService;

@RestController
public class JpaSupplierTypeMasterController {
	
	@Autowired
	JpaSupplierTypeMasterService jst;
	
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/getallsuppliertypemasterjpa")
	public List<SupplierTypeMasterEntity> getAllSupplierTypeMaster()
	{
		return jst.getAllSupplierTypeMaster();
	}
	

}
