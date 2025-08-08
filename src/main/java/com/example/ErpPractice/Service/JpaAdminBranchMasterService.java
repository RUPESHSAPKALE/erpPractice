package com.example.ErpPractice.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.Entity.AdminBranchMasterEntity;
import com.example.ErpPractice.Repository.JpaAdminBranchMasterRepo;

@Service
public class JpaAdminBranchMasterService {
	
	@Autowired
	JpaAdminBranchMasterRepo jabm;
	
	public List<AdminBranchMasterEntity> getAllAdminBranchMaster()
	{
		return jabm.getAllJpaAdminBranchMaster();
	}
	

}
