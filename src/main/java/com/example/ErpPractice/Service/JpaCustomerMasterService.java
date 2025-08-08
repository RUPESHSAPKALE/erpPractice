package com.example.ErpPractice.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;



import org.springframework.stereotype.Service;

import com.example.ErpPractice.Entity.CustomerMasterEntity;
import com.example.ErpPractice.Entity.ItemMasterEntity;
import com.example.ErpPractice.Repository.NativeQueryCustomerMasterRepo;


@Service
public class JpaCustomerMasterService {

	@Autowired
	NativeQueryCustomerMasterRepo ncmrepo;
	
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

	//Native Query Service
	
	public List<CustomerMasterEntity> getAllCustomerMaster()
	{
		return ncmrepo.getAllCustomerMasterByNative();
	}
		

	public void createCustomerMaster(CustomerMasterEntity CMEntity) {
	    ncmrepo.nativeinsertdata(
	    	
	        CMEntity.getCustName(),
	        CMEntity.getContactPerson(),
	        CMEntity.getBranch(),
	        CMEntity.getAddress1(),
	        CMEntity.getAddress2(),
	        CMEntity.getPinCode(),
	        CMEntity.getEmailId(),
	        CMEntity.getTelephone(),
	        CMEntity.getMobile(),
	        CMEntity.getFax(),
	        CMEntity.getWebsite(),
	        CMEntity.getGstIn(),
	        CMEntity.getRemarks(),
	        CMEntity.getUsername(),
	        CMEntity.getLoginBranch(),
	        CMEntity.getSystemEntryDate(),
	        CMEntity.getCustomerTypeId(),
	        CMEntity.getCityId(),
	        CMEntity.getStateId(),
	        CMEntity.getCountryId(),
	        CMEntity.getBranchId(),
	        CMEntity.getLoginUserId()
	    );
	}
	
	
	public CustomerMasterEntity getUserByNative(Integer id)
	{
		return ncmrepo.nativegetUserById(id);
		
	}
	

	public void deleteCustomerByNative(Integer id)
	{
		ncmrepo.deleteUserById(id);
	}
		
	
	public void updateCustomerMaster(Integer id, CustomerMasterEntity customerEntity) {
	    ncmrepo.updateCustomerMasterById(
	        id,
	        customerEntity.getCustCode(),
	        customerEntity.getCustName(),
	        customerEntity.getContactPerson(),
	        customerEntity.getBranch(),
	        customerEntity.getAddress1(),
	        customerEntity.getAddress2(),
	        customerEntity.getPinCode(),
	        customerEntity.getEmailId(),
	        customerEntity.getTelephone(),
	        customerEntity.getMobile(),
	        customerEntity.getFax(),
	        customerEntity.getWebsite(),
	        customerEntity.getGstIn(),
	        customerEntity.getRemarks(),
	        customerEntity.getUsername(),
	        customerEntity.getLoginBranch(),
	        customerEntity.getSystemEntryDate(),
	        customerEntity.getCustomerTypeId(),
	        customerEntity.getCityId(),
	        customerEntity.getStateId(),
	        customerEntity.getCountryId(),
	        customerEntity.getBranchId(),
	        customerEntity.getLoginUserId()
	    );
	}
	
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

	
//JPA Service
	
	public List<CustomerMasterEntity> getAllCustomer()
	{
		return ncmrepo.findAll();
	}
	
	public void createCustomer(CustomerMasterEntity CMEntity)
	{
		ncmrepo.save(CMEntity);
		
	}
	
	public Optional<CustomerMasterEntity> getCustomerById(Integer id)
	{
		return ncmrepo.findById(id);
		
	}
	
	public void deleteCustomer(Integer id)
	{
		ncmrepo.deleteById(id);
		
	}
	
	
	
	public void updateCustomer(CustomerMasterEntity updatedCustomer) {
	    Optional<CustomerMasterEntity> optionalCustomer = ncmrepo.findById(updatedCustomer.getId());

	    if (optionalCustomer.isPresent()) {
	        CustomerMasterEntity existingCustomer = optionalCustomer.get();

	        // Update existingCustomer fields with values from updatedCustomer
	        existingCustomer.setCustCode(updatedCustomer.getCustCode());
	        existingCustomer.setCustName(updatedCustomer.getCustName());
	        existingCustomer.setContactPerson(updatedCustomer.getContactPerson());
	        existingCustomer.setBranch(updatedCustomer.getBranch());
	        existingCustomer.setAddress1(updatedCustomer.getAddress1());
	        existingCustomer.setAddress2(updatedCustomer.getAddress2());
	        existingCustomer.setPinCode(updatedCustomer.getPinCode());
	        existingCustomer.setEmailId(updatedCustomer.getEmailId());
	        existingCustomer.setTelephone(updatedCustomer.getTelephone());
	        existingCustomer.setMobile(updatedCustomer.getMobile());
	        existingCustomer.setFax(updatedCustomer.getFax());
	        existingCustomer.setWebsite(updatedCustomer.getWebsite());
	        existingCustomer.setGstIn(updatedCustomer.getGstIn());
	        existingCustomer.setRemarks(updatedCustomer.getRemarks());
	        existingCustomer.setUsername(updatedCustomer.getUsername());
	        existingCustomer.setLoginBranch(updatedCustomer.getLoginBranch());
	        existingCustomer.setSystemEntryDate(updatedCustomer.getSystemEntryDate());
	        existingCustomer.setCustomerTypeId(updatedCustomer.getCustomerTypeId());
	        existingCustomer.setCityId(updatedCustomer.getCityId());
	        existingCustomer.setStateId(updatedCustomer.getStateId());
	        existingCustomer.setCountryId(updatedCustomer.getCountryId());
	        existingCustomer.setBranchId(updatedCustomer.getBranchId());
	        existingCustomer.setLoginUserId(updatedCustomer.getLoginUserId());

	        // Save updated entity
	        ncmrepo.save(existingCustomer);

	    } else {
	        throw new RuntimeException("Customer not found with id: " + updatedCustomer.getId());
	    }
	}



		
	


		
	
}
