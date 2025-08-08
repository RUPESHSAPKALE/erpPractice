package com.example.ErpPractice.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.ErpPractice.Entity.CityMasterEntity;

public interface JpaCityMasterRepo extends JpaRepository<CityMasterEntity, Integer> {
	
	@Query(value = "CALL getAllCitiesDataByState(:id)",nativeQuery=true)
	List<CityMasterEntity> getAllJpaCityMaster(@Param("id") int cityId);


}
