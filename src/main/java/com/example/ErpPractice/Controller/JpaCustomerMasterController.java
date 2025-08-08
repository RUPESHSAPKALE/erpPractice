package com.example.ErpPractice.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.Entity.CustomerMasterEntity;

import com.example.ErpPractice.Service.JpaCustomerMasterService;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class JpaCustomerMasterController {
	
	@Autowired
	JpaCustomerMasterService jcmservice;
	
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

	
	//Native Query Controller

	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/getallnativecustomermaster")
	public List<CustomerMasterEntity> getAllHibernate()
	{
		return jcmservice.getAllCustomerMaster();
	}
	
	@CrossOrigin(origins = "http://localhost:3000")
	 @PostMapping("/createnativecustomermaster")
	 public void CreateJPA(@RequestBody CustomerMasterEntity CMEntity)
	 {
	     jcmservice.createCustomerMaster(CMEntity);
	 }
	 
	@CrossOrigin(origins = "http://localhost:3000")
	     @GetMapping("/getnativecustomermasterbyid/{id}")
	    public CustomerMasterEntity getCustomerMasterById(@PathVariable Integer id) {
	        return jcmservice.getUserByNative(id);
	    }

	 	@CrossOrigin(origins = "http://localhost:3000")
	    @DeleteMapping("/deletenativecustomermaster/{id}")
		public void DeleteByIdJpa(@PathVariable Integer id)
		{
	    	jcmservice.deleteCustomerByNative(id);
		}
	    
	 	@CrossOrigin(origins = "http://localhost:3000")
        @PutMapping("/updatenativecustomermaster/{id}")
	    public ResponseEntity<String> updateItemMaster(@PathVariable("id") Integer id, @RequestBody CustomerMasterEntity CMEntity) {
	    	jcmservice.updateCustomerMaster(id, CMEntity);
	        return ResponseEntity.ok("Item Master updated successfully with id = " + id);
	    }


////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

//	    JPA  Controller
	    
	    @CrossOrigin(origins = "http://localhost:3000")
	    @GetMapping("/jpagetallcustomermaster")
	    public List<CustomerMasterEntity> getAllCustomers() {
	        return jcmservice.getAllCustomer();
	    }

	    @CrossOrigin(origins = "http://localhost:3000")
	    @PostMapping("/jpasavecustomermaster")
	    public ResponseEntity<String> createUser(@RequestBody CustomerMasterEntity CMEntity) {
	        jcmservice.createCustomer(CMEntity);
	        return ResponseEntity.ok("Customer Master created successfully");
	    }


	    @GetMapping("/jpagebyidcustomermaster/{id}")
	    public ResponseEntity<?> getCustomerById(@PathVariable Integer id) {
	        Optional<CustomerMasterEntity> itemOptional = jcmservice.getCustomerById(id);
	        if (itemOptional.isPresent()) {
	            return ResponseEntity.ok(itemOptional.get());
	        } else {
	            return ResponseEntity.status(404).body("Customer Master with id " + id + " not found");
	        }
	    }

	    
	    
	    @DeleteMapping("/jpadeletecustomermaster/{id}")
	    public ResponseEntity<String> deleteUser(@PathVariable Integer id) {
	        jcmservice.deleteCustomer(id);
	        return ResponseEntity.ok("Customer Master with id " + id + " deleted successfully");
	    }
	    
	    
	    @PutMapping("/jpaupdatecustomermaster/{id}")
	    public void updateCustomerMaster(@PathVariable Integer id, @RequestBody CustomerMasterEntity updatedCustomer) {
	        jcmservice.updateCustomerMaster(id, updatedCustomer);
	    }

	 
	 
	 
	

}
