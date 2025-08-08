package com.example.ErpPractice.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.Entity.CustomerMasterEntity;
import com.example.ErpPractice.Entity.ItemMasterEntity;
import com.example.ErpPractice.Entity.SupplierMasterEntity;
import com.example.ErpPractice.Service.SFSupplierMasterService;

@RestController
public class SFSupplierMasterController {
	
	 @Autowired
	 private SFSupplierMasterService supplyMasterService;
	 
	
	  @PostMapping("/savesuppliermastersessionfactory")
	    public String saveSupplierMaster(@RequestBody SupplierMasterEntity supplierMasterEntity) {
	        try {
	        	supplyMasterService.saveSupplierMaster(supplierMasterEntity);
	            return "Supplier saved successfully!";
	        } catch (Exception e) {
	            e.printStackTrace();
	            return "Error while saving item.";
	        }
	    }
	  
	  
	  
	  @GetMapping("/getallsuppliermastersessionfactory")
	    public ResponseEntity<List<SupplierMasterEntity>> getAllSupplierMaster() {
	        List<SupplierMasterEntity> supplierList = supplyMasterService.getAllSupplierMaster();

	        if (supplierList == null || supplierList.isEmpty()) {
	            return ResponseEntity.noContent().build();
	        } else {
	            return ResponseEntity.ok(supplierList);
	        }
	    }
	  
	 
	  
	  @DeleteMapping("/deletesuppliermastersessionfactory/{id}")
	    public void deleteSupplierMaster(@PathVariable Integer id) {
	        try {
	        	supplyMasterService.deleteSupplierMaster(id);
	             ResponseEntity.ok("Supplier with ID " + id + " deleted successfully.");
	        } catch (Exception e) {
	            e.printStackTrace(); 
	            
	        }
	    }
	    

	  
	    
	    @GetMapping("/getbyidsuppliermastersessionfactory/{id}")
		public SupplierMasterEntity getByIdSupplierMaster(@PathVariable Integer id)
		{
			return supplyMasterService.GetByIdSupplierMaster(id);
		}

	    
	    
	    
	    @PutMapping("/updatesuppliermastersessionfactory/{id}")
	    public ResponseEntity<String> updateSupplierMaster(@PathVariable int id, @RequestBody SupplierMasterEntity supplier) {
	        try {
	        	supplyMasterService.updateSupplierMaster(id, supplier);
	            return ResponseEntity.ok("Supplier updated successfully.");
	        } catch (Exception e) {
	            e.printStackTrace();
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating supplier.");
	        }
	    }
}
