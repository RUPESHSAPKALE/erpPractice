package com.example.ErpPractice.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.Entity.CityMasterEntity;
import com.example.ErpPractice.Service.JpaCityMasterServcie;

@RestController
public class JpaCityMasterController {
	
	@Autowired
	JpaCityMasterServcie jcm;
	
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/getallcitymasterjpa/{cityId}")
	public List<CityMasterEntity> getAllStateMaster(@PathVariable int cityId)
	{
		return jcm.getAllCityMaster(cityId);
	}

}
