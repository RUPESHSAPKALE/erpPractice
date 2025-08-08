package com.example.ErpPractice.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.Entity.CountryMasterEntity;
import com.example.ErpPractice.Repository.JpaCountryMasterRepo;

@Service
public class JpaCountryMasterService {
	
	@Autowired
	JpaCountryMasterRepo cmr;
	
	public List<CountryMasterEntity> getAllCountryMaster()
	{
		return cmr.getAllJpaCountryMaster();
	}

}
