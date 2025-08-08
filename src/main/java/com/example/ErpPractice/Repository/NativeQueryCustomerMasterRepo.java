package com.example.ErpPractice.Repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.ErpPractice.Entity.CustomerMasterEntity;


import jakarta.transaction.Transactional;

public interface NativeQueryCustomerMasterRepo extends JpaRepository<CustomerMasterEntity , Integer>
{
	
	@Query(value = "CALL master_customer_master_getAll()",nativeQuery=true)
	List<CustomerMasterEntity> getAllCustomerMasterByNative();
	
	
	@Modifying   
	@Transactional
	@Query(value = "CALL master_customer_master_save(  :custName, :contactPerson, :branch, :address1, :address2, :pinCode, :emailId, :telephone, :mobile, :fax, :website, :gstIn, :remarks, :username, :loginBranch, :systemEntryDate, :customerTypeId, :cityId, :stateId, :countryId, :branchId, :loginUserId)", nativeQuery = true)
	void nativeinsertdata(
		
	    @Param("custName") String custName,
	    @Param("contactPerson") String contactPerson,
	    @Param("branch") String branch,
	    @Param("address1") String address1,
	    @Param("address2") String address2,
	    @Param("pinCode") Integer pinCode,
	    @Param("emailId") String emailId,
	    @Param("telephone") Long telephone,
	    @Param("mobile") Long mobile,
	    @Param("fax") String fax,
	    @Param("website") String website,
	    @Param("gstIn") String gstIn,
	    @Param("remarks") String remarks,
	    @Param("username") String username,
	    @Param("loginBranch") String loginBranch,
	    @Param("systemEntryDate") String systemEntryDate,
	    @Param("customerTypeId") Integer customerTypeId,
	    @Param("cityId") Integer cityId,
	    @Param("stateId") Integer stateId,
	    @Param("countryId") Integer countryId,
	    @Param("branchId") Integer branchId,
	    @Param("loginUserId") Integer loginUserId
	);

	
	@Query(value = "CALL master_customer_master_getById(:id)", nativeQuery = true)
	CustomerMasterEntity nativegetUserById(@Param("id") Integer id);
	
	
	@Transactional
	@Modifying
	@Query(value = "CALL master_customer_master_deleteById(:id)", nativeQuery = true)
	void deleteUserById(@Param("id") Integer id);
	
	

	
	
	
	@Transactional
	@Modifying
	@Query(value = "CALL master_customer_master_update(:id, :custCode, :custName, :contactPerson, :branch, :address1, :address2, :pinCode, :emailId, :telephone, :mobile, :fax, :website, :gstIn, :remarks, :username, :loginBranch, :systemEntryDate, :customerTypeId, :cityId, :stateId, :countryId, :branchId, :loginUserId)", nativeQuery = true)
	void updateCustomerMasterById(
	    @Param("id") Integer id,
	    @Param("custCode") String custCode,
	    @Param("custName") String custName,
	    @Param("contactPerson") String contactPerson,
	    @Param("branch") String branch,
	    @Param("address1") String address1,
	    @Param("address2") String address2,
	    @Param("pinCode") Integer pinCode,
	    @Param("emailId") String emailId,
	    @Param("telephone") Long telephone,
	    @Param("mobile") Long mobile,
	    @Param("fax") String fax,
	    @Param("website") String website,
	    @Param("gstIn") String gstIn,
	    @Param("remarks") String remarks,
	    @Param("username") String username,
	    @Param("loginBranch") String loginBranch,
	    @Param("systemEntryDate") String systemEntryDate,
	    @Param("customerTypeId") Integer customerTypeId,
	    @Param("cityId") Integer cityId,
	    @Param("stateId") Integer stateId,
	    @Param("countryId") Integer countryId,
	    @Param("branchId") Integer branchId,
	    @Param("loginUserId") Integer loginUserId
	);






}
