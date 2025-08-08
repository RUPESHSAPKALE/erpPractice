package com.example.ErpPractice.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.Entity.StateMasterEntity;
import com.example.ErpPractice.Service.JpaStateMasterServcie;

@RestController
public class JpaStateMasterController {
	
	@Autowired
	JpaStateMasterServcie jsm;
	
	
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/getallstatemasterjpa/{stateId}")
	public List<StateMasterEntity> getAllStateMaster(@PathVariable int stateId)
	{
		return jsm.getAllStateMaster(stateId);
	}

}
