package com.example.ErpPractice.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.Entity.SupplierMasterEntity;
import com.example.ErpPractice.Repository.JdbcSupplierMasterRepo;

@Service
public class JdbcSupplierMasterService {
	
	@Autowired
	JdbcSupplierMasterRepo cmr;
	
	
	public List<SupplierMasterEntity> getAll()
	{
		return cmr.getAllSupplierMaster();
}
	
	public SupplierMasterEntity getById(Integer id)
	{
		return cmr.getByIdSupplierMaster(id);
	}
	
	
	public void saveSupplierMaster(SupplierMasterEntity supplier)
	{
		cmr.insertSupplierMaster(supplier);
	}
	
	public void deleteSupplierMaster(Integer id)
	{
		cmr.deleteSupplierMaster(id);
	}
	
	public void updateSupplierMaster(Integer id , SupplierMasterEntity supplier)
	{
		 cmr.updateSupplierMaster(id, supplier);
	}
	
	
	
}
