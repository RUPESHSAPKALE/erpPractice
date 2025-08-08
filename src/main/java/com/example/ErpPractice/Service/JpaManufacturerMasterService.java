package com.example.ErpPractice.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.Entity.ItemMasterEntity;
import com.example.ErpPractice.Entity.ManufacturerMasterEntity;
import com.example.ErpPractice.Repository.JpaManufacturerMasterRepo;


@Service
public class JpaManufacturerMasterService {
	
	@Autowired
	JpaManufacturerMasterRepo mfm;
	
	
	public List<ManufacturerMasterEntity> getAllManufacturerMaster()
	{
		return mfm.getAllJpaManufacturerMaster();
	}
	
	public List<ManufacturerMasterEntity> getAllManufacturerMaster1()
	{
		return mfm.findAll();
	}

}
