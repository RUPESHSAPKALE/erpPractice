package com.example.ErpPractice.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.ErpPractice.Entity.CountryMasterEntity;

public interface JpaCountryMasterRepo extends JpaRepository<CountryMasterEntity, Integer> {
	
	@Query(value = "CALL getAllCountryData()",nativeQuery=true)
	List<CountryMasterEntity> getAllJpaCountryMaster();


}