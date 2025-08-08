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
//import com.example.ErpPractice.Entity.CustomerMasterEntity;
//import com.example.ErpPractice.Service.JpaCategoryMasterService;
//
//@RestController
//public class JpaCategoryMasterController {
//	
//	@Autowired
//	JpaCategoryMasterService jcmservice;
//	
//	@CrossOrigin(origins = "http://localhost:3000")
//    @GetMapping("/jpagetallcategorymaster")
//    public List<CategoryMasterEntity> getAllCategory() {
//        return jcmservice.getAllCustomer();
//    }
//	
//	
//	 @CrossOrigin(origins = "http://localhost:3000")
//	    @PostMapping("/jpasavecategorymaster")
//	    public ResponseEntity<String> createUser(@RequestBody CategoryMasterEntity CMEntity) {
//	        jcmservice.createCategory(CMEntity);
//	        return ResponseEntity.ok("Category created successfully");
//	    }
//
//}
