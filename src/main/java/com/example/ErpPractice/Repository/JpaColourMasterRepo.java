package com.example.ErpPractice.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.ErpPractice.Entity.ColourMasterEntity;

@Repository
public interface JpaColourMasterRepo extends JpaRepository<ColourMasterEntity , Integer> {
	
	
	@Query(value = "CALL getAllColourMasterData()",nativeQuery=true)
	List<ColourMasterEntity> getAllJpaColourMaster();


}
