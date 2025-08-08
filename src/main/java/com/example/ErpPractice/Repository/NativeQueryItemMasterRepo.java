package com.example.ErpPractice.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.ErpPractice.Entity.ItemMasterEntity;

import jakarta.transaction.Transactional;


public interface NativeQueryItemMasterRepo extends JpaRepository<ItemMasterEntity , Long>{
	
	
	@Query(value = "SELECT COUNT(*) FROM item_master WHERE item_name = :itemName", nativeQuery = true)
	Long checkItemNameExists(@Param("itemName") String itemName);


	
	@Query(value = "CALL master_item_master_getAll()",nativeQuery=true)
	List<ItemMasterEntity> getAllItemMasterByNative();
	
	
	
	@Modifying   
	@Transactional
	@Query(value = "CALL master_item_master_save(:itemName, :material, :itemType, :itemSubType, :hsnCode, :gstRate, :purchaseCost, :sellingPrice, :username, :loginBranch, :systemEntryDate, :rawMaterial, :subCategoryId, :manufacturerId, :colourId, :unitId, :branchId, :categoryId, :drawingNo, :specification)", nativeQuery = true)
	void insertViaSP(
	    @Param("itemName") String itemName,
	    @Param("material") String material,
	    @Param("itemType") String itemType,
	    @Param("itemSubType") String itemSubType,
	    @Param("hsnCode") String hsnCode,
	    @Param("gstRate") Double gstRate,
	    @Param("purchaseCost") Double purchaseCost,
	    @Param("sellingPrice") Double sellingPrice,
	    @Param("username") String username,
	    @Param("loginBranch") String loginBranch,
	    @Param("systemEntryDate") String systemEntryDate,
	    @Param("rawMaterial") String rawMaterial,
	    @Param("subCategoryId") Integer subCategoryId,
	    @Param("manufacturerId") Integer manufacturerId,
	    @Param("colourId") Integer colourId,
	    @Param("unitId") Integer unitId,
	    @Param("branchId") Integer branchId,
	    @Param("categoryId") Integer categoryId,
	    @Param("drawingNo") String drawingNo,
	    @Param("specification") String specification
	);

	
	
	@Query(value = "CALL master_item_master_getById(:id)", nativeQuery = true)
	ItemMasterEntity nativegetUserById(@Param("id") Long id);

	
	
	@Transactional
	@Modifying
	@Query(value = "CALL master_item_master_deleteById(:id)", nativeQuery = true)
	void deleteUserById(@Param("id") Long id);

	
	
	
	@Transactional
	@Modifying
	@Query(value = "CALL master_item_master_update(:id, :branchId, :categoryId, :colourId, :drawingNo, :gstRate, :hsnCode, :itemCode, :itemName, :itemSubType, :itemType, :loginBranch, :manufacturerId, :material, :purchaseCost, :rawMaterial, :sellingPrice, :specification, :subCategoryId, :systemEntryDate, :unitId, :username)", nativeQuery = true)
	void updateItemMasterById(
	    @Param("id") Integer id, // ← FIXED here
	    @Param("branchId") Integer branchId,
	    @Param("categoryId") Integer categoryId,
	    @Param("colourId") Integer colourId,
	    @Param("drawingNo") String drawingNo,
	    @Param("gstRate") Double gstRate,
	    @Param("hsnCode") String hsnCode,
	    @Param("itemCode") String itemCode,
	    @Param("itemName") String itemName,
	    @Param("itemSubType") String itemSubType,
	    @Param("itemType") String itemType,
	    @Param("loginBranch") String loginBranch,
	    @Param("manufacturerId") Integer manufacturerId,
	    @Param("material") String material,
	    @Param("purchaseCost") Double purchaseCost,
	    @Param("rawMaterial") String rawMaterial,
	    @Param("sellingPrice") Double sellingPrice,
	    @Param("specification") String specification,
	    @Param("subCategoryId") Integer subCategoryId,
	    @Param("systemEntryDate") String systemEntryDate,
	    @Param("unitId") Integer unitId,
	    @Param("username") String username
	);



	

}
