package com.example.ErpPractice.Service;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.Entity.CustomerMasterEntity;
import com.example.ErpPractice.Entity.ItemMasterEntity;
import com.example.ErpPractice.HibernateUtil.HibernateUtil;

@Service
public class SFCustomerMasterService {
	
	@Autowired
	HibernateUtil hibernateutil;
	
	
//SAVE CUSTOMER MASTER
	
	public void saveCustomerMaster(CustomerMasterEntity customer) {
	    SessionFactory sessionFactory = hibernateutil.getSessionFactory();
	    Session session = sessionFactory.openSession();
	    org.hibernate.Transaction transaction = null;

	    try {
	        transaction = session.beginTransaction();

	        session.createNativeQuery(
	            "CALL master_customer_master_save( :cust_name, :contact_person, :branch, :address1, :address2, :pin_code,     :email_id, :telephone, :mobile, :fax, :website, :gst_in, :remarks, :username,    :login_branch, :system_entry_date, :customer_type_id, :city_id, :state_id, :country_id, 	            :branch_id, :login_user_id)", CustomerMasterEntity.class)
	            
	            .setParameter("cust_name", customer.getCustName())
	            .setParameter("contact_person", customer.getContactPerson())
	            .setParameter("branch", customer.getBranch())
	            .setParameter("address1", customer.getAddress1())
	            .setParameter("address2", customer.getAddress2())
	            .setParameter("pin_code", customer.getPinCode())
	            .setParameter("email_id", customer.getEmailId())
	            .setParameter("telephone", customer.getTelephone())
	            .setParameter("mobile", customer.getMobile())
	            .setParameter("fax", customer.getFax())
	            .setParameter("website", customer.getWebsite())
	            .setParameter("gst_in", customer.getGstIn())
	            .setParameter("remarks", customer.getRemarks())
	            .setParameter("username", customer.getUsername())
	            .setParameter("login_branch", customer.getLoginBranch())
	            .setParameter("system_entry_date", customer.getSystemEntryDate())
	            .setParameter("customer_type_id", customer.getCustomerTypeId())
	            .setParameter("city_id", customer.getCityId())
	            .setParameter("state_id", customer.getStateId())
	            .setParameter("country_id", customer.getCountryId())
	            .setParameter("branch_id", customer.getBranchId())
	            .setParameter("login_user_id", customer.getLoginUserId())

	            .executeUpdate();

	        transaction.commit();
	    } catch (Exception e) {
	        if (transaction != null) transaction.rollback();
	        e.printStackTrace();
	    } finally {
	        session.close();
	    }
	}


//	GET ALL CUSTOMER MASTER
		
	public List<CustomerMasterEntity> getAllCustomerMaster() {
  	    SessionFactory sessionFactory = hibernateutil.getSessionFactory(); // Ensure HibernateUtil has getSessionFactory()

  	    Session session = sessionFactory.openSession();
  	    org.hibernate.Transaction transaction = null;
  	    List<CustomerMasterEntity> customermaster = null;
  	    
  	    try {
  	        transaction = session.beginTransaction();  	        
  	        customermaster = session.createNativeQuery("CALL master_customer_master_getAll", CustomerMasterEntity.class).getResultList(); //Entity User andquery (From User) must be same
  	        transaction.commit();
  	    } catch (Exception e) {
  	        if (transaction != null) transaction.rollback();
  	        e.printStackTrace();
  	    } finally {
  	        session.close();
  	    }

  	    return customermaster;
  	}

	
// GET BY ID CUSTOMER MASTER
	
	public CustomerMasterEntity GetByCustomerMaster(Integer id) {
  	    SessionFactory sessionFactory = hibernateutil.getSessionFactory(); 

  	    Session session = sessionFactory.openSession();
  	    org.hibernate.Transaction transaction = null;
  	   CustomerMasterEntity customermasterentity = null;

  	    try {
  	        transaction = session.beginTransaction();

  	        
  	      customermasterentity = (CustomerMasterEntity) session.createNativeQuery(" CALL master_customer_master_getById(:id)", CustomerMasterEntity.class)
  	        .setParameter("id", id)
  	      .getSingleResult();

  	        transaction.commit();
  	    } catch (Exception e) {
  	        if (transaction != null) transaction.rollback();
  	        e.printStackTrace();
  	    } finally {
  	        session.close();
  	    }

  	    return customermasterentity;
  	}
  
	
// DELETE BY ID CUSTOMER MASTER
	
	public void deleteCustomerMaster(Integer id) {
  	    SessionFactory sessionFactory = hibernateutil.getSessionFactory(); 

  	    Session session = sessionFactory.openSession();
  	    org.hibernate.Transaction transaction = null;
  	    

  	    try {
  	        transaction = session.beginTransaction();

  	        
  	        session.createNativeQuery("CALL master_customer_master_deleteById( :id)", CustomerMasterEntity.class)
  	        .setParameter("id", id)
  	        .executeUpdate();


  	        transaction.commit();
  	    } catch (Exception e) {
  	        if (transaction != null) transaction.rollback();
  	        e.printStackTrace();
  	    } finally {
  	        session.close();
  	    }

  	}

	
// UPDATE CUSTOMER BY ID
	
	
	public void updateCustomerMaster(Integer id, CustomerMasterEntity item) {
	    SessionFactory sessionFactory = hibernateutil.getSessionFactory();
	    Session session = sessionFactory.openSession();
	    Transaction transaction = null;

	    try {
	        transaction = session.beginTransaction();

	        session.createNativeQuery(
	            "CALL master_customer_master_update(:p_id, :p_cust_code, :p_cust_name, :p_contact_person, :p_branch, " +
	            ":p_address1, :p_address2, :p_pin_code, :p_email_id, :p_telephone, :p_mobile, :p_fax, :p_website, " +
	            ":p_gst_in, :p_remarks, :p_username, :p_login_branch, :p_system_entry_date, :p_customer_type_id, " +
	            ":p_city_id, :p_state_id, :p_country_id, :p_branch_id, :p_login_user_id)"
	        )
	        .setParameter("p_id", id) // use id parameter here
	        .setParameter("p_cust_code", item.getCustCode())
	        .setParameter("p_cust_name", item.getCustName())
	        .setParameter("p_contact_person", item.getContactPerson())
	        .setParameter("p_branch", item.getBranch())
	        .setParameter("p_address1", item.getAddress1())
	        .setParameter("p_address2", item.getAddress2())
	        .setParameter("p_pin_code", item.getPinCode())
	        .setParameter("p_email_id", item.getEmailId())
	        .setParameter("p_telephone", item.getTelephone())
	        .setParameter("p_mobile", item.getMobile())
	        .setParameter("p_fax", item.getFax())
	        .setParameter("p_website", item.getWebsite())
	        .setParameter("p_gst_in", item.getGstIn())
	        .setParameter("p_remarks", item.getRemarks())
	        .setParameter("p_username", item.getUsername())
	        .setParameter("p_login_branch", item.getLoginBranch())
	        .setParameter("p_system_entry_date", item.getSystemEntryDate())
	        .setParameter("p_customer_type_id", item.getCustomerTypeId())
	        .setParameter("p_city_id", item.getCityId())
	        .setParameter("p_state_id", item.getStateId())
	        .setParameter("p_country_id", item.getCountryId())
	        .setParameter("p_branch_id", item.getBranchId())
	        .setParameter("p_login_user_id", item.getLoginUserId())
	        .executeUpdate(); // correctly placed here

	        transaction.commit();
	    } catch (Exception e) {
	        if (transaction != null) transaction.rollback();
	        e.printStackTrace();
	    } finally {
	        session.close();
	    }
	}


	
	

}
