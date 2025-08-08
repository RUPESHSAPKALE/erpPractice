package com.example.ErpPractice.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.Entity.ColourMasterEntity;
import com.example.ErpPractice.Repository.JpaColourMasterRepo;

@Service
public class JpaColourMasterService {
	
	
	@Autowired
	JpaColourMasterRepo jcm;
	
	public List<ColourMasterEntity> getAllColourMaster()
	{
		return jcm.getAllJpaColourMaster();
	}
	

}
