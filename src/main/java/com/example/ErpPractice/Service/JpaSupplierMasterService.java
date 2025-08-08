package com.example.ErpPractice.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.Entity.CustomerMasterEntity;
import com.example.ErpPractice.Entity.SupplierMasterEntity;
import com.example.ErpPractice.Repository.JpaSupplierMasterRepo;

@Service
public class JpaSupplierMasterService {
	
	@Autowired
	JpaSupplierMasterRepo jsmp;
	
	public List<SupplierMasterEntity> getAllSupplierMaster()
	{
		return jsmp.getAllJpaSupplierMaster();
	}
	
	
	public void saveSupplierMaster(SupplierMasterEntity SMEntity) {
	    jsmp.saveJpaSupplierMaster(	
	        SMEntity.getSuppName(),
	        SMEntity.getContactPerson(),
	        SMEntity.getBranch(),
	        SMEntity.getAddress1(),
	        SMEntity.getAddress2(),
	         SMEntity.getPinCode(),
	        SMEntity.getEmailId(),
	        SMEntity.getTelephone(),
	        SMEntity.getMobile(),
	        SMEntity.getFax(),
	        SMEntity.getWebsite(),
	        SMEntity.getGstIn(),
	        SMEntity.getRemarks(),
	        SMEntity.getUsername(),
	        SMEntity.getLoginBranch(),
	        SMEntity.getSystemEntryDate(),
	        SMEntity.getSuppTypeId(),
	        SMEntity.getCountryId(),
	        SMEntity.getStateId(),
	        SMEntity.getCityId(),
	        SMEntity.getBranchId(),
	        SMEntity.getLoginUserId()
	    );
	}

	
	public SupplierMasterEntity getByIdSupplierMaster(Integer id)
	{
		return jsmp.getByIdSupplierMaster(id);
		
	}
	

	public void deleteSupplierMaster(Integer id)
	{
		jsmp.deleteByIdSupplierMaster(id);
	}

	
	public void updateSupplierMaster(Integer id, SupplierMasterEntity supplierEntity) {
	    jsmp.updateSupplierMasterById(
	        id,
	        supplierEntity.getSuppCode(),
	        supplierEntity.getSuppName(),
	        supplierEntity.getContactPerson(),
	        supplierEntity.getBranch(),
	        supplierEntity.getAddress1(),
	        supplierEntity.getAddress2(),
	        supplierEntity.getPinCode(),
	        supplierEntity.getEmailId(),
	        supplierEntity.getTelephone(),
	        supplierEntity.getMobile(),
	        supplierEntity.getFax(),
	        supplierEntity.getWebsite(),
	        supplierEntity.getGstIn(),
	        supplierEntity.getRemarks(),
	        supplierEntity.getUsername(),
	        supplierEntity.getLoginBranch(),
	        supplierEntity.getSystemEntryDate(),
	        supplierEntity.getSuppTypeId(),
	        supplierEntity.getCountryId(),
	        supplierEntity.getStateId(),
	        supplierEntity.getCityId(),
	        supplierEntity.getBranchId(),
	        supplierEntity.getLoginUserId()
	    );
	}


	

}
