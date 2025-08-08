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

import com.example.ErpPractice.Entity.ItemMasterEntity;
import com.example.ErpPractice.Repository.JdbcItemMasterRepo;
import com.example.ErpPractice.Service.SFItemMasterService;

@RestController
public class SFItemMasterController {
	


	    @Autowired
	    private SFItemMasterService itemMasterService;
	    
	    @Autowired
	    private JdbcItemMasterRepo item;
	    
//////////////////////////////////////////////////////////////////////////////////////////////////////////////

//HIBERNATE CONTROLLERS
	    

	    @PostMapping("/hibernatesaveitemmaster")
	    public String saveItem(@RequestBody ItemMasterEntity itemMasterEntity) {
	        try {
	            itemMasterService.saveItemMaster(itemMasterEntity);
	            return "Item saved successfully!";
	        } catch (Exception e) {
	            e.printStackTrace();
	            return "Error while saving item.";
	        }
	    }
	    
	    
	    @GetMapping("/hibernategetallitemmaster")
	    public ResponseEntity<List<ItemMasterEntity>> getAllItems() {
	        List<ItemMasterEntity> itemList = itemMasterService.getAllItemMaster();

	        if (itemList == null || itemList.isEmpty()) {
	            return ResponseEntity.noContent().build();
	        } else {
	            return ResponseEntity.ok(itemList);
	        }
	    }
	    
	    
	    
//	    @DeleteMapping("/hibernatedeleteitemmaster/{id}")
//	    public void deleteItem(@PathVariable int id) {
//	        try {
//	            itemMasterService.deleteItemMaster(id);
//	             ResponseEntity.ok("Item with ID " + id + " deleted successfully.");
//	        } catch (Exception e) {
//	            e.printStackTrace(); 
//	            
//	        }
//	    }
	    

	    
	    @GetMapping("/hibernategetbyiditem_master/{id}")
		public ItemMasterEntity getSUserById(@PathVariable Long id)
		{
			return itemMasterService.GetByIdItemMaster(id);
		}
	    
	    
	    
	    @PutMapping("/hibernateupdateitemmaster")
		public void sFUpdateUser(@RequestBody ItemMasterEntity itemMasterEntity)
		{
	    	itemMasterService.updateItemMaster(itemMasterEntity);
		}
	    
	   	


////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

//JDBC CONTROLLERS

@GetMapping("/jdbcgetallitemmaster")
public List<ItemMasterEntity> getAllItemsMaster() {
    return item.getAll();
}



@GetMapping("/jdbcgetbyiditemmaster/{id}")
public ItemMasterEntity getByIdItemMaster(@PathVariable int id) {
	return item.getByIdItemMaster(id);
}



//@DeleteMapping("/jdbcdeleteitemmaster/{id}")
//public void deleteItemMaster(@PathVariable int id) {
//    try {
//        itemMasterService.deleteItemMaster(id);
//         ResponseEntity.ok("Item with ID " + id + " deleted successfully.");
//    } catch (Exception e) {
//        e.printStackTrace(); 
//        
//    }
//}




@PostMapping("/jdbcsaveitemmaster")
public String saveItemMaster(@RequestBody ItemMasterEntity itemMasterEntity) {
    try {
        item.insert(itemMasterEntity);
        return "Item saved successfully!";
    } catch (Exception e) {
        e.printStackTrace();
        return "Error while saving item.";
    }
}




@PutMapping("/jdbcupdateitemmaster/{id}")
public ResponseEntity<String> updateItemMaster(
        @PathVariable int id,
        @RequestBody ItemMasterEntity itemMasterEntity) {
    
    try {
        item.update(id, itemMasterEntity); // Call the service/repo method
        return ResponseEntity.ok("ItemMaster updated successfully.");
    } catch (Exception e) {
        e.printStackTrace();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                             .body("Failed to update ItemMaster.");
    }
}





}
      






