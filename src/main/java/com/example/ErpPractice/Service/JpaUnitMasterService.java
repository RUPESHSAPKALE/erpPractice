package com.example.ErpPractice.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.Entity.UnitMasterEntity;
import com.example.ErpPractice.Repository.JpaUnitMasterRepo;

@Service
public class JpaUnitMasterService {
	
	@Autowired
	JpaUnitMasterRepo jum;
	
	public List<UnitMasterEntity> getAllUnitMaster()
	{
		return jum.getAllJpaUnitMaster();
	}

}
