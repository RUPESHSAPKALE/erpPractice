package com.example.ErpPractice.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.Entity.ItemMasterEntity;
import com.example.ErpPractice.Service.JpaItemMasterService;

@RestController
public class JpaItemMasterController {

	@Autowired
	JpaItemMasterService jimservice;
	
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

	//Native Query Controller
	
	// Controller
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/api/item/exists")
	public ResponseEntity<Boolean> checkItemNameExists(@RequestParam String name) {
	    boolean exists = jimservice.existsByItemName(name);
	    return ResponseEntity.ok(exists);
	}


	
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/getAllNativeItemMaster")
	public List<ItemMasterEntity>getAllHibernate()
	{
		return jimservice.getAllItemMaster();
	}
	
	@CrossOrigin(origins = "http://localhost:3000")
     @PostMapping("/createnativeItemMaster")
	    public void CreateJPA(@RequestBody ItemMasterEntity IMEntity)
	    {
		    jimservice.createItemMaster(IMEntity);
	    }
	 
	    
	 
	@CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/getnativeitemmasterbyid/{id}")
	    public ItemMasterEntity getItemMasterById(@PathVariable Long id) {
	        return jimservice.getUserByNative(id);
	    }

	
     	@CrossOrigin(origins = "http://localhost:3000")
	    @DeleteMapping("/deletenativeitemmaster/{id}")
		public void DeleteByIdJpa(@PathVariable Long id)
		{
	    	jimservice.deleteUserByNative(id);
		}
	    
	    
		@CrossOrigin(origins = "http://localhost:3000")
	    @PutMapping("/updatenativeitemmaster/{id}")
	    public ResponseEntity<String> updateItemMaster(@PathVariable("id") Integer id, @RequestBody ItemMasterEntity IMEntity) {
	        jimservice.updateItemMaster(id, IMEntity);
	        return ResponseEntity.ok("Item Master updated successfully with id = " + id);
	    }
	    
	    
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

//	    JPA  Controller
	    
	    @GetMapping("/jpagetallitemmaster")
	    public List<ItemMasterEntity> getAllUsers() {
	        return jimservice.getAllUser();
	    }

	   
	    @PostMapping("/jpasaveitemmaster")
	    public ResponseEntity<String> createUser(@RequestBody ItemMasterEntity IMEntity) {
	        jimservice.createUser(IMEntity);
	        return ResponseEntity.ok("Item Master created successfully");
	    }

		@CrossOrigin(origins = "http://localhost:3000")
	    @GetMapping("/jpagebyidtitemmaster/{id}")
	    public ResponseEntity<?> getUserById(@PathVariable Long id) {
	        Optional<ItemMasterEntity> itemOptional = jimservice.getUserById(id);
	        if (itemOptional.isPresent()) {
	            return ResponseEntity.ok(itemOptional.get());
	        } else {
	            return ResponseEntity.status(404).body("Item Master with id " + id + " not found");
	        }
	    }

	    
	    @DeleteMapping("/jpadeleteitemmaster/{id}")
	    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
	        jimservice.deleteUser(id);
	        return ResponseEntity.ok("Item Master with id " + id + " deleted successfully");
	    }
	    
	    
	    
	    @PutMapping("/jpaupdateitemmaster")
	    public ResponseEntity<String> updateItem(@RequestBody ItemMasterEntity updatedItem) {
	        try {
	            jimservice.updateItem(updatedItem);
	            return ResponseEntity.ok("Item updated successfully");
	        } catch (RuntimeException e) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	        }
	    }
}
