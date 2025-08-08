package com.example.ErpPractice.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.ErpPractice.Entity.ManufacturerMasterEntity;

public interface JpaManufacturerMasterRepo extends JpaRepository<ManufacturerMasterEntity, Integer> 
{
	
	@Query(value = "CALL getAllManufacturerMasterData()",nativeQuery=true)
	List<ManufacturerMasterEntity> getAllJpaManufacturerMaster();


}
