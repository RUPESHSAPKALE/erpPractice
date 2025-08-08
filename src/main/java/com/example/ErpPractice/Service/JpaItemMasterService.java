package com.example.ErpPractice.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.Entity.ItemMasterEntity;
import com.example.ErpPractice.Repository.NativeQueryItemMasterRepo;

@Service
public class JpaItemMasterService {
	
	@Autowired
	NativeQueryItemMasterRepo nqRepo;
	
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

	//Native Query Service
	
	public List<ItemMasterEntity> getAllItemMaster()
	{
		return nqRepo.getAllItemMasterByNative();
	}
	

	public void createItemMaster(ItemMasterEntity IMEntity) {
	    nqRepo.insertViaSP(
	        IMEntity.getItem_name(),
	        IMEntity.getMaterial(),
	        IMEntity.getItem_type(),
	        IMEntity.getItem_sub_type(),
	        IMEntity.getHsn_code(),
	        IMEntity.getGst_rate(),
	        IMEntity.getPurchase_cost(),
	        IMEntity.getSelling_price(),
	        IMEntity.getUsername(),
	        IMEntity.getLogin_branch(),
	        IMEntity.getSystem_entry_date(),
	        IMEntity.getRaw_material(),
	        IMEntity.getSub_category_id(),
	        IMEntity.getManufacturer_id(),
	        IMEntity.getColour_id(),
	        IMEntity.getUnit_id(),
	        IMEntity.getBranch_id(),
	        IMEntity.getCategory_id(),
	        IMEntity.getDrawing_no(),
	        IMEntity.getSpecification()
	    );
	}
	
	
	public ItemMasterEntity getUserByNative(Long id)
	{
		return nqRepo.nativegetUserById(id);
		
	}
	
	public void deleteUserByNative(Long id)
	{
		nqRepo.deleteUserById(id);
	}

	
	public void updateItemMaster(Integer id, ItemMasterEntity itemEntity) {
	    nqRepo.updateItemMasterById(
	        id,
	        itemEntity.getBranch_id(),
	        itemEntity.getCategory_id(),
	        itemEntity.getColour_id(),
	        itemEntity.getDrawing_no(),
	        itemEntity.getGst_rate(),
	        itemEntity.getHsn_code(),
	        itemEntity.getItem_code(),
	        itemEntity.getItem_name(),
	        itemEntity.getItem_sub_type(),
	        itemEntity.getItem_type(),
	        itemEntity.getLogin_branch(),
	        itemEntity.getManufacturer_id(),
	        itemEntity.getMaterial(),
	        itemEntity.getPurchase_cost(),
	        itemEntity.getRaw_material(),
	        itemEntity.getSelling_price(),
	        itemEntity.getSpecification(),
	        itemEntity.getSub_category_id(),
	        itemEntity.getSystem_entry_date(),
	        itemEntity.getUnit_id(),
	        itemEntity.getUsername()
	    );
	}

/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

	//JPA Service
	
	// Service
	public boolean existsByItemName(String name) {
	    return nqRepo.checkItemNameExists(name) > 0;
	}



	
	public List<ItemMasterEntity> getAllUser()
	{
		return nqRepo.findAll();
	}
	
	public void createUser(ItemMasterEntity IMEntity)
	{
		nqRepo.save(IMEntity);
		
	}
	
	public Optional<ItemMasterEntity> getUserById(Long id)
	{
		return nqRepo.findById(id);
		
	}
	
	public void deleteUser(Long id)
	{
		nqRepo.deleteById(id);
		
	}
	
	
	public void updateItem(ItemMasterEntity updatedItem) {
	    Optional<ItemMasterEntity> optionalItem = nqRepo.findById((long) updatedItem.getId());
	    
	    if (optionalItem.isPresent()) {
	        ItemMasterEntity existingItem = optionalItem.get();
	        
	        existingItem.setBranch_id(updatedItem.getBranch_id());
	        existingItem.setCategory_id(updatedItem.getCategory_id());
	        existingItem.setColour_id(updatedItem.getColour_id());
	        existingItem.setDrawing_no(updatedItem.getDrawing_no());
	        existingItem.setGst_rate(updatedItem.getGst_rate());
	        existingItem.setHsn_code(updatedItem.getHsn_code());
	        existingItem.setItem_code(updatedItem.getItem_code());
	        existingItem.setItem_name(updatedItem.getItem_name());
	        existingItem.setItem_sub_type(updatedItem.getItem_sub_type());
	        existingItem.setItem_type(updatedItem.getItem_type());
	        existingItem.setLogin_branch(updatedItem.getLogin_branch());
	        existingItem.setManufacturer_id(updatedItem.getManufacturer_id());
	        existingItem.setMaterial(updatedItem.getMaterial());
	        existingItem.setPurchase_cost(updatedItem.getPurchase_cost());
	        existingItem.setRaw_material(updatedItem.getRaw_material());
	        existingItem.setSelling_price(updatedItem.getSelling_price());
	        existingItem.setSpecification(updatedItem.getSpecification());
	        existingItem.setSub_category_id(updatedItem.getSub_category_id());
	        existingItem.setSystem_entry_date(updatedItem.getSystem_entry_date());
	        existingItem.setUnit_id(updatedItem.getUnit_id());
	        existingItem.setUsername(updatedItem.getUsername());

	        nqRepo.save(existingItem);
	    } else {
	        throw new RuntimeException("Item not found with id: " + updatedItem.getId());
	    }
	}


}
