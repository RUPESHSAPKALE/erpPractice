//package com.example.ErpPractice.Service;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.example.ErpPractice.Entity.CategoryMasterEntity;
//import com.example.ErpPractice.Entity.SubCategoryMasterEntity;
//import com.example.ErpPractice.Repository.NativeQuerySubCategoryMasterRepo;
//
//@Service
//public class JpaSubCategoryMasterService {
//	
//	@Autowired
//	NativeQuerySubCategoryMasterRepo ncmrepo;
//	
//	public List<SubCategoryMasterEntity> getAllCustomer()
//	{
//		return ncmrepo.findAll();
//	}
//	
//	public void createSubCategory(SubCategoryMasterEntity CMEntity)
//	{
//		ncmrepo.save(CMEntity);
//		
//	}
//
//}
