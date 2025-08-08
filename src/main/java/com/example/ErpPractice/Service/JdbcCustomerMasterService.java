//package com.example.ErpPractice.Service;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.example.ErpPractice.Entity.CustomerMasterEntity;
//import com.example.ErpPractice.Repository.JdbcCustomerMasterRepo;
//
//@Service
//public class JdbcCustomerMasterService {
//	
//	@Autowired
//	JdbcCustomerMasterRepo cmr;
//	
//	
//	public List<CustomerMasterEntity> getAll()
//	{
//		return cmr.getAllCustomerMaster();
//
//	}
//	
//	
//	public CustomerMasterEntity getById(Integer id)
//	{
//		return cmr.getByIdCustomer(id);
//	}
//	
//	
//	public void saveCustomerMaster(CustomerMasterEntity customer)
//	{
//		cmr.insert(customer);
//	}
//	
//	
//	public void deleteCustomerMaster(Integer id)
//	{
//		cmr.delete(id);
//	}
//	
//	public void updateCustomerMaster(Integer id , CustomerMasterEntity customer)
//	{
//		 cmr.update(id, customer);
//	}
//
//}
