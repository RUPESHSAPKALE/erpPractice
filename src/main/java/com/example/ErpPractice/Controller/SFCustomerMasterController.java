//package com.example.ErpPractice.Controller;
//
//import java.util.ArrayList;
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.example.ErpPractice.Entity.CustomerMasterEntity;
//import com.example.ErpPractice.Entity.ItemMasterEntity;
//import com.example.ErpPractice.Service.JdbcCustomerMasterService;
//import com.example.ErpPractice.Service.SFCustomerMasterService;
//
//@RestController
//public class SFCustomerMasterController {
//	
//	@Autowired
//	SFCustomerMasterService sfcustomer;
//	
//	@Autowired
//	JdbcCustomerMasterService jcm;
//	
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
////	SESSION FACTORY CONTROLLER
//	
//	@CrossOrigin(origins = "http://localhost:3000")
//@PostMapping("/savesfcustomermaster")
//    public String saveCustomer(@RequestBody CustomerMasterEntity customer) {
//        try {
//        	sfcustomer.saveCustomerMaster(customer);
//            return "Customer saved successfully!";
//        } catch (Exception e) {
//            e.printStackTrace();
//            return "Error while saving customer: " + e.getMessage();
//        }
//    }
//    
//    
//    
//    @GetMapping("/getallsfcustomermaster")
//    public List<CustomerMasterEntity> getAllCustomerMaster() {
//        try {
//            List<CustomerMasterEntity> customers = sfcustomer.getAllCustomerMaster();
//            return customers;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return new ArrayList<>();  // return empty list in case of error
//        }
//    }
//    
//    
//    @GetMapping("/getbyidsfcustomermaster/{id}")
//  		public CustomerMasterEntity getSUserById(@PathVariable Integer id)
//  		{
//  			return sfcustomer.GetByCustomerMaster(id);
//  		}
//
//    
//    
//    @DeleteMapping("/deletebyidsfcustomermaster/{id}")
//    public void deleteItem(@PathVariable int id) {
//        try {
//        	sfcustomer.deleteCustomerMaster(id);
//             ResponseEntity.ok("Item with ID " + id + " deleted successfully.");
//        } catch (Exception e) {
//            e.printStackTrace(); 
//            
//        }
//    }
//    
//    
//    @PutMapping("/updateCustomerMaster/{id}")
//    public ResponseEntity<String> updateCustomerMaster(@PathVariable int id, @RequestBody CustomerMasterEntity customer) {
//        try {
//            sfcustomer.updateCustomerMaster(id, customer); // call service layer
//            return ResponseEntity.ok("Customer updated successfully.");
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating customer.");
//        }
//    }
//    
///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//    
////JDBC CONTROLLERS
//    
//    
//    @GetMapping("/getalljdbccustomermaster")
//    public List<CustomerMasterEntity> getAlljdbcCustomerMaster() {
//        try {
//            List<CustomerMasterEntity> customers = jcm.getAll();
//            return customers;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return new ArrayList<>();  // return empty list in case of error
//        }
//    }
//    
//    
//    @PostMapping("/savejdbccustomermaster")
//    public String saveCustomerMaster(@RequestBody CustomerMasterEntity customer) {
//        try {
//        	jcm.saveCustomerMaster(customer);
//            return "Customer saved successfully!";
//        } catch (Exception e) {
//            e.printStackTrace();
//            return "Error while saving customer: " + e.getMessage();
//        }
//    }
//    
//    
//    
//    
//    
//    @GetMapping("/getbyidjdbccustomermaster/{id}")
//  		public CustomerMasterEntity getUserByIdCustomerMaster(@PathVariable Integer id)
//  		{
//  			return jcm.getById(id);
//  		}
//
//    
//    
//    
//    @DeleteMapping("/deletebyidjdbccustomermaster/{id}")
//    public void deleteCustomerMaster(@PathVariable int id) {
//        try {
//        	jcm.deleteCustomerMaster(id);
//             ResponseEntity.ok("Customer with ID " + id + " deleted successfully.");
//        } catch (Exception e) {
//            e.printStackTrace(); 
//            
//        }
//    }
//    
//    
//    @PutMapping("/updatejdbcCustomerMaster/{id}")
//    public ResponseEntity<String> updateCustomerMasterByJdbc(@PathVariable int id, @RequestBody CustomerMasterEntity customer) {
//        try {
//            jcm.updateCustomerMaster(id, customer);
//            return ResponseEntity.ok("Customer updated successfully.");
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating customer.");
//        }
//    }
//
//
//
//
//
//
//}
