package com.example.ErpPractice.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.ErpPractice.Entity.CustomerMasterEntity;
import com.example.ErpPractice.Entity.SupplierMasterEntity;

import jakarta.transaction.Transactional;

public interface JpaSupplierMasterRepo extends JpaRepository<SupplierMasterEntity , Integer> {
	
	
	@Query(value = "CALL master_supplier_master_getAll()",nativeQuery=true)
	List<SupplierMasterEntity> getAllJpaSupplierMaster();
	
	
	@Modifying   
	@Transactional
	@Query(value = "CALL master_supplier_master_save( :suppName, :contactPerson, :branch, :address1, :address2, :pinCode, :emailId, :telephone, :mobile, :fax, :website, :gstIn, :remarks, :username, :loginBranch, :systemEntryDate, :suppTypeId, :countryId, :stateId, :cityId, :branchId, :loginUserId)", nativeQuery = true)
	void saveJpaSupplierMaster(
	    @Param("suppName") String suppName,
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
	    @Param("suppTypeId") Integer suppTypeId,
	    @Param("countryId") Integer countryId,
	    @Param("stateId") Integer stateId,
	    @Param("cityId") Integer cityId,
	    @Param("branchId") Integer branchId,
	    @Param("loginUserId") Integer loginUserId
	);


	
	@Query(value = "CALL master_supplier_master_getById(:id)", nativeQuery = true)
	SupplierMasterEntity getByIdSupplierMaster(@Param("id") Integer id);
	
	
	@Transactional
	@Modifying
	@Query(value = "CALL master_supplier_master_deleteById(:id)", nativeQuery = true)
	void deleteByIdSupplierMaster(@Param("id") Integer id);
	

	


	@Transactional
	@Modifying
	@Query(value = "CALL master_supplier_master_update(:id, :suppCode, :suppName, :contactPerson, :branch, :address1, :address2, :pinCode, :emailId, :telephone, :mobile, :fax, :website, :gstIn, :remarks, :username, :loginBranch, :systemEntryDate, :suppTypeId, :countryId, :stateId, :cityId, :branchId, :loginUserId)", nativeQuery = true)
	void updateSupplierMasterById(
	    @Param("id") Integer id,
	    @Param("suppCode") String suppCode,
	    @Param("suppName") String suppName,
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
	    @Param("suppTypeId") Integer suppTypeId,
	    @Param("countryId") Integer countryId,
	    @Param("stateId") Integer stateId,
	    @Param("cityId") Integer cityId,
	    @Param("branchId") Integer branchId,
	    @Param("loginUserId") Integer loginUserId
	);

	
	
	
	

}
