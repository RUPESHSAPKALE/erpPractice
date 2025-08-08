package com.example.ErpPractice.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.Entity.CityMasterEntity;
import com.example.ErpPractice.Repository.JpaCityMasterRepo;

@Service
public class JpaCityMasterServcie {
	
	@Autowired
	JpaCityMasterRepo jcm;
	
	public List<CityMasterEntity> getAllCityMaster(int cityId)
	{
		return jcm.getAllJpaCityMaster(cityId);
	}
	

}
