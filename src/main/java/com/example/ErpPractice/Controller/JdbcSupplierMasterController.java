package com.example.ErpPractice.Controller;

import java.util.ArrayList;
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


import com.example.ErpPractice.Entity.SupplierMasterEntity;
import com.example.ErpPractice.Service.JdbcSupplierMasterService;

@RestController
public class JdbcSupplierMasterController {
	

	@Autowired
	JdbcSupplierMasterService jsm;
    
    @GetMapping("/getallsuppliermasterjdbc")
    public List<SupplierMasterEntity> getAllJdbcSupplierMaster() {
        try {
            List<SupplierMasterEntity> supplier = jsm.getAll();
            return supplier;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();  
        }
    }
    
    
    @GetMapping("/getbyidsuppliermasterjdbc/{id}")
		public SupplierMasterEntity getByIdJdbcSupplierMaster(@PathVariable Integer id)
		{
			return jsm.getById(id);
		}
    
    
    
    @PostMapping("/savesuppliermasterjdbc")
    public String saveJdbcSupplierMaster(@RequestBody SupplierMasterEntity supplier) {
        try {
        	jsm.saveSupplierMaster(supplier);
            return "Supplier saved successfully!";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error while saving supplier: " + e.getMessage();
        }
    }
    
    
    @DeleteMapping("/deletesuppliermasterjdbc/{id}")
    public void deleteJdbcSupplierMaster(@PathVariable int id) {
        try {
        	jsm.deleteSupplierMaster(id);
             ResponseEntity.ok("Supplier with ID " + id + " deleted successfully.");
        } catch (Exception e) {
            e.printStackTrace(); 
            
        }
    }
    
    
    @PutMapping("/updatesuppliermasterjdbc/{id}")
    public ResponseEntity<String> updateJdbcSupplierMaster(@PathVariable int id, @RequestBody SupplierMasterEntity supplier) {
        try {
            jsm.updateSupplierMaster(id, supplier);
            return ResponseEntity.ok("Supplier updated successfully.");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating supplier.");
        }
    }

    



}
