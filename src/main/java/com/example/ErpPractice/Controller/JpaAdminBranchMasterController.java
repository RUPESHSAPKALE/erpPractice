package com.example.ErpPractice.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.Entity.AdminBranchMasterEntity;
import com.example.ErpPractice.Service.JpaAdminBranchMasterService;

@RestController
public class JpaAdminBranchMasterController {
	
	@Autowired
	JpaAdminBranchMasterService jmc;

	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/getalladminbranchmasterjpa")
	public List<AdminBranchMasterEntity> getAllAdminBranchMaster()
	{
		return jmc.getAllAdminBranchMaster();
	}


}
