package com.example.ErpPractice.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.Entity.SupplierTypeMasterEntity;
import com.example.ErpPractice.Repository.JpaSupplierTypeMasterRepo;

@Service
public class JpaSupplierTypeMasterService {
	
	@Autowired
	JpaSupplierTypeMasterRepo jst;
	
	public List<SupplierTypeMasterEntity> getAllSupplierTypeMaster()
	{
		return jst.getAllJpaSupplierTypeMaster();
	}

}
