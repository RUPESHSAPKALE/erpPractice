package com.example.ErpPractice.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.Entity.CustomerTypeMasterEntity;
import com.example.ErpPractice.Repository.JpaCustomerTypeMasterRepo;

@Service
public class JpaCustomerTypeMasterService {
	
	@Autowired
	JpaCustomerTypeMasterRepo jct;
	
	
	public List<CustomerTypeMasterEntity> getAllCustomerTypeMaster()
	{
		return jct.getAllJpaCustomerTypeMaster();
	}

}
