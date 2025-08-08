package com.example.ErpPractice.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.Entity.SupplierMasterEntity;
import com.example.ErpPractice.Service.JpaSupplierMasterService;

@RestController
public class JpaSupplierMasterController {
	
	@Autowired
	JpaSupplierMasterService jsm;
	
	
	@GetMapping("/getallsuppliermasterjpa")
	public List<SupplierMasterEntity> getAllSupplierMaster()
	{
		return jsm.getAllSupplierMaster();
	}
	
	@PostMapping("/savesuppliermasterjpa")
	 public void saveSupplierMaster(@RequestBody SupplierMasterEntity CMEntity)
	 {
		jsm.saveSupplierMaster(CMEntity);
	 }
	
	
	    @GetMapping("/getbyidsuppliermasterjpa/{id}")
	    public SupplierMasterEntity getByIdSupplierMaster(@PathVariable Integer id) {
	        return jsm.getByIdSupplierMaster(id);
	    }

	    
	    @DeleteMapping("/deletesuppliermasterjpa/{id}")
		public void DeleteSupplierMaster(@PathVariable Integer id)
		{
	    	jsm.deleteSupplierMaster(id);
		}

	
	    @PutMapping("/updatesuppliermasterjpa/{id}")
	    public ResponseEntity<String> updateSupplierMaster(@PathVariable("id") Integer id, @RequestBody SupplierMasterEntity SMEntity) {
	        jsm.updateSupplierMaster(id, SMEntity);
	        return ResponseEntity.ok("Supplier Master updated successfully with id = " + id);
	    }

}
