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

import com.example.ErpPractice.Entity.MachinevsCheckPointEntity;
import com.example.ErpPractice.Entity.SupplierMasterEntity;
import com.example.ErpPractice.Service.JpaMachinevsCheckPointService;

@RestController
public class JpaMachinevsCheckPointController {
	
	@Autowired
	JpaMachinevsCheckPointService jmcp;

	
	@GetMapping("/getallmachinevscheckpointjpa")
	public List<MachinevsCheckPointEntity> getAllSupplierMaster()
	{
		return jmcp.getAllSupplierMaster();
	}
	
	
	@PostMapping("/savemachinevscheckpointjpa")
	 public void saveMachinevsCheckPOint(@RequestBody MachinevsCheckPointEntity MCPEntity)
	 {
		jmcp.saveMachinevsCheckPoint(MCPEntity);
	 }
	
	
	    @GetMapping("/getbyidmachinevscheckpointjpa/{id}")
	    public MachinevsCheckPointEntity getByIdMachinevsCheckPoint(@PathVariable Integer id) {
	        return jmcp.getByIdMachinevsCheckPoint(id);
	    }

	    
	    @DeleteMapping("/deletemachinevscheckpointjpa/{id}")
		public void DeleteMachinevsCheckPoint(@PathVariable Integer id)
		{
	    	jmcp.deleteMachinevsCheckPoint(id);
		}

	
	    @PutMapping("/updatemachinevscheckpointjpa/{id}")
	    public ResponseEntity<String> updateMachinevsCheckPoint(@PathVariable("id") Integer id, @RequestBody MachinevsCheckPointEntity MCPEntity) {
	        jmcp.updateMachinevsCheckPoint(id, MCPEntity);
	        return ResponseEntity.ok("Machine vs Checkpoint updated successfully with id = " + id);
	    }
	
}
