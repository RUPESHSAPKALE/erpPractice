package com.example.ErpPractice.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.ErpPractice.Entity.UnitMasterEntity;

public interface JpaUnitMasterRepo extends JpaRepository<UnitMasterEntity, Integer> {
	
	@Query(value = "CALL getAllUnitMasterData()",nativeQuery=true)
	List<UnitMasterEntity> getAllJpaUnitMaster();


}
