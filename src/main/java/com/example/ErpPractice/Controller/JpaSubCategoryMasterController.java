//package com.example.ErpPractice.Controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.example.ErpPractice.Entity.CategoryMasterEntity;
//import com.example.ErpPractice.Entity.SubCategoryMasterEntity;
//import com.example.ErpPractice.Service.JpaSubCategoryMasterService;
//
//@RestController
//public class JpaSubCategoryMasterController {
//	
//		
//		@Autowired
//		JpaSubCategoryMasterService jcmservice;
//		
//		@CrossOrigin(origins = "http://localhost:3000")
//	    @GetMapping("/jpagetallsubcategorymaster")
//	    public List<SubCategoryMasterEntity> getAllSubCategory() {
//	        return jcmservice.getAllCustomer();
//	    }
//		
//		
//		 @CrossOrigin(origins = "http://localhost:3000")
//		    @PostMapping("/jpasavesubcategorymaster")
//		    public ResponseEntity<String> createUser(@RequestBody SubCategoryMasterEntity CMEntity) {
//		        jcmservice.createSubCategory(CMEntity);
//		        return ResponseEntity.ok("Sub-Category created successfully");
//		    }
//
//	}
//
//
//
