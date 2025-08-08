package com.example.ErpPractice.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.ErpPractice.Entity.StateMasterEntity;

@Repository
public interface JpaStateMasterRepo extends JpaRepository<StateMasterEntity, Integer> {
	
	@Query(value = "CALL getAllStateDataByCountry(:id)",nativeQuery=true)
	List<StateMasterEntity> getAllJpaStateMaster(@Param("id") int stateId);


}
