package com.example.ErpPractice.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.ErpPractice.Entity.CustomerTypeMasterEntity;

@Repository
public interface JpaCustomerTypeMasterRepo extends JpaRepository<CustomerTypeMasterEntity, Integer> 
{
	
	@Query(value = "CALL getAllCustomerTypeId()",nativeQuery=true)
	List<CustomerTypeMasterEntity> getAllJpaCustomerTypeMaster();

}
