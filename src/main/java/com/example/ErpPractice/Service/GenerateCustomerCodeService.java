//package com.example.ErpPractice.Service;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.example.ErpPractice.Repository.GenerateCustomerCodeRepo;
//
//import jakarta.transaction.Transactional;
//
//@Service
//public class GenerateCustomerCodeService {
//	
//	@Autowired
//	GenerateCustomerCodeRepo gcr;
//	
//	
//	@Transactional 
//    public String getNextCustomerCode() {
//        return gcr.generateCustomerCode();
//    }
//
//}
