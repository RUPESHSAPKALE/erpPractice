//package com.example.ErpPractice.Controller;
//
//import java.util.Map;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.example.ErpPractice.Service.GenerateCustomerCodeService;
//
//@RestController
//public class GenerateCustomerCodeController {
//	
//	@Autowired
//	GenerateCustomerCodeService gcs;
//	
//	@CrossOrigin(origins = "http://localhost:3000")
//	   @GetMapping("/customerCode")
//	    public Map<String, String> getNextCustomerCode() {
//	        return Map.of("nextCustomerCode", gcs.getNextCustomerCode());
//	    }
//
//}
