package com.example.ErpPractice.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.ErpPractice.Entity.SupplierTypeMasterEntity;

public interface JpaSupplierTypeMasterRepo extends JpaRepository<SupplierTypeMasterEntity, Integer> {
	
	@Query(value = "CALL getAllSupplierTypeMasterData",nativeQuery=true)
	List<SupplierTypeMasterEntity> getAllJpaSupplierTypeMaster();


}
