//package com.example.ErpPractice.Controller;
//
//import java.util.ArrayList;
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.example.ErpPractice.Entity.MachinevsCheckPointEntity;
//import com.example.ErpPractice.Entity.SupplierMasterEntity;
//import com.example.ErpPractice.Service.JdbcMachinevsCheckPointService;
//
//@RestController
//public class JdbcMachinevsCheckPointController {
//	
//	@Autowired
//	JdbcMachinevsCheckPointService jdbcmachinevscheck;
//
//	
//	 @GetMapping("/getallmachinevscheckpointjdbc")
//	    public List<MachinevsCheckPointEntity> getAllJdbcMachinevsCheckPoint() {
//	        try {
//	            List<MachinevsCheckPointEntity> machinevscheckpoint = jdbcmachinevscheck.getAll();
//	            return machinevscheckpoint;
//	        } catch (Exception e) {
//	            e.printStackTrace();
//	            return new ArrayList<>();  
//	        }
//	    }
//	 
//	 
//	 
//	 @GetMapping("/getbyidmachinevscheckpointjdbc/{id}")
//		public MachinevsCheckPointEntity getByIdJdbcMachinevsCheckPoint(@PathVariable Integer id)
//		{
//			return jdbcmachinevscheck.getById(id);
//		}
// 
//	 
//	 
//	 @PostMapping("/savemachinevscheckpointjdbc")
//	    public String saveJdbcMachinevsCheckPoint(@RequestBody MachinevsCheckPointEntity machinevscheckpoint) {
//	        try {
//	        	jdbcmachinevscheck.saveMachinevsCheckPoint(machinevscheckpoint);
//	            return "Machine vs Check point saved successfully!";
//	        } catch (Exception e) {
//	            e.printStackTrace();
//	            return "Error while saving machine vs check point: " + e.getMessage();
//	        }
//	    }
//	   
//	
//	 
//	 
//	 @DeleteMapping("/deletemachinevscheckpointjdbc/{id}")
//	    public void deleteJdbcMachinevsCheckPoint(@PathVariable int id) {
//	        try {
//	        	jdbcmachinevscheck.deleteMachinevsCheckPoint(id);
//	             ResponseEntity.ok("MachinevsCheck point with ID " + id + " deleted successfully.");
//	        } catch (Exception e) {
//	            e.printStackTrace(); 
//	            
//	        }
//	    }
//	 
//	 
//	 
//	 @PutMapping("/updatemachinevscheckpointjdbc/{id}")
//	    public ResponseEntity<String> updateJdbcMachinevsCheckPoint(@PathVariable int id, @RequestBody MachinevsCheckPointEntity machinevscheckpoint) {
//	        try {
//	        	jdbcmachinevscheck.updateMachinevsCheckPoint(id, machinevscheckpoint);
//	            return ResponseEntity.ok("Machine vs check point  updated successfully.");
//	        } catch (Exception e) {
//	            e.printStackTrace();
//	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating machine vs checkpoint.");
//	        }
//	    }
//
//
//}
