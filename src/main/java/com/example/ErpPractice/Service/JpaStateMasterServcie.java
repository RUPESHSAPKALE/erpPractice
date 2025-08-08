package com.example.ErpPractice.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.Entity.StateMasterEntity;
import com.example.ErpPractice.Repository.JpaStateMasterRepo;

@Service
public class JpaStateMasterServcie {
	
	@Autowired
	JpaStateMasterRepo jsr;
	
	public List<StateMasterEntity> getAllStateMaster(int stateId)
	{
		return jsr.getAllJpaStateMaster(stateId);
	}
}
