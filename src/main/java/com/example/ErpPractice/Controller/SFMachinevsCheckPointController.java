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

import com.example.ErpPractice.Entity.MachinevsCheckPointEntity;
import com.example.ErpPractice.Service.SFMachinevsCheckPointService;

@RestController
public class SFMachinevsCheckPointController {
	
	@Autowired
	SFMachinevsCheckPointService machinevscheckpoint;
	
	  @PostMapping("/savemachinevscheckpointsessionfactory")
	    public String saveSupplierMaster(@RequestBody MachinevsCheckPointEntity machinevscheckpointentity) {
	        try {
	        	machinevscheckpoint.saveMachinevsCheckPoint(machinevscheckpointentity);
	            return "Machine vs checkpoint saved successfully!";
	        } catch (Exception e) {
	            e.printStackTrace();
	            return "Error while saving machine vs check point.";
	        }
	    }
	  
	  
	  
	  @GetMapping("/getallmachinevscheckpointsessionfactory")
	    public ResponseEntity<List<MachinevsCheckPointEntity>> getAllMachinevsCheckPoint() {
	        List<MachinevsCheckPointEntity> machineList = machinevscheckpoint.getAllMachinevsCheckPoints();

	        if (machineList == null || machineList.isEmpty()) {
	            return ResponseEntity.noContent().build();
	        } else {
	            return ResponseEntity.ok(machineList);
	        }
	    }
	  
	  
	 
	  
	  @DeleteMapping("/deletemachinevscheckpointsessionfactory/{id}")
	    public void deleteSupplierMaster(@PathVariable Integer id) {
	        try {
	        	machinevscheckpoint.deleteMachinevsCheckPoint(id);
	             ResponseEntity.ok("Supplier with ID " + id + " deleted successfully.");
	        } catch (Exception e) {
	            e.printStackTrace(); 
	            
	        }
	    }
	    

	  
	    
	    @GetMapping("/getbyidmachinevscheckpointsessionfactory/{id}")
		public MachinevsCheckPointEntity getByIdMachinevsCheckPoint(@PathVariable Integer id)
		{
			return machinevscheckpoint.GetByIdMachinevsCheckPoint(id);
		}

	    
	    
	    
	    @PutMapping("/updatemachinevscheckpointsessionfactory/{id}")
	    public ResponseEntity<String> updateMachinevsCheckPoint(@PathVariable Integer id, @RequestBody MachinevsCheckPointEntity machine) {
	        try {
	        	machinevscheckpoint.updateMachinevsCheckPoint(id, machine);
	            return ResponseEntity.ok("Machine vs Check Point updated successfully.");
	        } catch (Exception e) {
	            e.printStackTrace();
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                                 .body("Error updating Machine vs Check Point.");
	        }
	    }



}
