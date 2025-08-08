package com.example.ErpPractice.Service;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.Entity.CustomerMasterEntity;
import com.example.ErpPractice.Entity.ItemMasterEntity;
import com.example.ErpPractice.Entity.SupplierMasterEntity;
import com.example.ErpPractice.HibernateUtil.HibernateUtil;

@Service
public class SFSupplierMasterService {
	
	@Autowired
	HibernateUtil hibernateutil;
	
	
//SAVE SUPPLIER MASTER
	
	public void saveSupplierMaster(SupplierMasterEntity supplier) {
	    SessionFactory sessionFactory = hibernateutil.getSessionFactory(); 
	    Session session = sessionFactory.openSession();
	    org.hibernate.Transaction transaction = null;

	    try {
	        transaction = session.beginTransaction();

	        session.createNativeQuery(
	            "CALL master_supplier_master_save( :supp_name, :contact_person, :branch, :address1, :address2, :pin_code, :email_id, :telephone, :mobile, :fax, :website, :gst_in, :remarks, :username, :login_branch, :system_entry_date, :supp_type_id, :country_id, :state_id, :city_id, :branch_id, :login_user_id)",
	            SupplierMasterEntity.class
	        )
	        .setParameter("supp_name", supplier.getSuppName())
	        .setParameter("contact_person", supplier.getContactPerson())
	        .setParameter("branch", supplier.getBranch())
	        .setParameter("address1", supplier.getAddress1())
	        .setParameter("address2", supplier.getAddress2())
	        .setParameter("pin_code", supplier.getPinCode())
	        .setParameter("email_id", supplier.getEmailId())
	        .setParameter("telephone", supplier.getTelephone())
	        .setParameter("mobile", supplier.getMobile())
	        .setParameter("fax", supplier.getFax())
	        .setParameter("website", supplier.getWebsite())
	        .setParameter("gst_in", supplier.getGstIn())
	        .setParameter("remarks", supplier.getRemarks())
	        .setParameter("username", supplier.getUsername())
	        .setParameter("login_branch", supplier.getLoginBranch())
	        .setParameter("system_entry_date", supplier.getSystemEntryDate())
	        .setParameter("supp_type_id", supplier.getSuppTypeId())
	        .setParameter("country_id", supplier.getCountryId())
	        .setParameter("state_id", supplier.getStateId())
	        .setParameter("city_id", supplier.getCityId())
	        .setParameter("branch_id", supplier.getBranchId())
	        .setParameter("login_user_id", supplier.getLoginUserId())
	        .executeUpdate();

	        transaction.commit();
	    } catch (Exception e) {
	        if (transaction != null) transaction.rollback();
	        e.printStackTrace();
	    } finally {
	        session.close();
	    }
	}
	
	
	
	
//	GET ALL SUPPLIER MASTER
	
		public List<SupplierMasterEntity> getAllSupplierMaster() {
  	    SessionFactory sessionFactory = hibernateutil.getSessionFactory(); // Ensure HibernateUtil has getSessionFactory()

  	    Session session = sessionFactory.openSession();
  	    org.hibernate.Transaction transaction = null;
  	    List<SupplierMasterEntity> suppliermaster = null;

  	    try {
  	        transaction = session.beginTransaction();

  	        
  	      suppliermaster = session.createNativeQuery("CALL master_supplier_master_getAll",SupplierMasterEntity.class).getResultList(); 

  	        transaction.commit();
  	    } catch (Exception e) {
  	        if (transaction != null) transaction.rollback();
  	        e.printStackTrace();
  	    } finally {
  	        session.close();
  	    }

  	    return suppliermaster;
  	}
		
		
		
//		DELETE SUPPLIER MASTER	
		public void deleteSupplierMaster(int id) {
	  	    SessionFactory sessionFactory = hibernateutil.getSessionFactory(); 

	  	    Session session = sessionFactory.openSession();
	  	    org.hibernate.Transaction transaction = null;
	  	    

	  	    try {
	  	        transaction = session.beginTransaction();
      	        session.createNativeQuery("CALL master_supplier_master_deleteById( :id)", SupplierMasterEntity.class)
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
		
		
		
//		GET BY ID SUPPLIER MASTER
		
		public SupplierMasterEntity GetByIdSupplierMaster(Integer id) {
	  	    SessionFactory sessionFactory = hibernateutil.getSessionFactory(); 

	  	    Session session = sessionFactory.openSession();
	  	    org.hibernate.Transaction transaction = null;
	  	   SupplierMasterEntity suppliermasterentity = null;

	  	    try {
	  	        transaction = session.beginTransaction();

	  	        
	  	      suppliermasterentity = (SupplierMasterEntity) session.createNativeQuery(" CALL master_supplier_master_getById(:id)", SupplierMasterEntity.class)
	  	        .setParameter("id", id)
	  	      .getSingleResult();

	  	        transaction.commit();
	  	    } catch (Exception e) {
	  	        if (transaction != null) transaction.rollback();
	  	        e.printStackTrace();
	  	    } finally {
	  	        session.close();
	  	    }

	  	    return suppliermasterentity;
	  	}

		

//		UPDATE  SUPPLIER MASTER
		
		public void updateSupplierMaster(Integer id, SupplierMasterEntity supplier) {
		    SessionFactory sessionFactory = hibernateutil.getSessionFactory();
		    Session session = sessionFactory.openSession();
		    Transaction transaction = null;

		    try {
		        transaction = session.beginTransaction();

		        session.createNativeQuery(
		            "CALL master_supplier_master_update(:id, :supp_code, :supp_name, :contact_person, :branch, :address1, :address2, :pin_code, :email_id, :telephone, :mobile, :fax, :website, :gst_in, :remarks, :username, :login_branch, :system_entry_date, :supp_type_id, :country_id, :state_id, :city_id, :branch_id, :login_user_id)"
		        )
		        .setParameter("id", id)
		        .setParameter("supp_code", supplier.getSuppCode())
		        .setParameter("supp_name", supplier.getSuppName())
		        .setParameter("contact_person", supplier.getContactPerson())
		        .setParameter("branch", supplier.getBranch())
		        .setParameter("address1", supplier.getAddress1())
		        .setParameter("address2", supplier.getAddress2())
		        .setParameter("pin_code", supplier.getPinCode())
		        .setParameter("email_id", supplier.getEmailId())
		        .setParameter("telephone", supplier.getTelephone())
		        .setParameter("mobile", supplier.getMobile())
		        .setParameter("fax", supplier.getFax())
		        .setParameter("website", supplier.getWebsite())
		        .setParameter("gst_in", supplier.getGstIn())
		        .setParameter("remarks", supplier.getRemarks())
		        .setParameter("username", supplier.getUsername())
		        .setParameter("login_branch", supplier.getLoginBranch())
		        .setParameter("system_entry_date", supplier.getSystemEntryDate())
		        .setParameter("supp_type_id", supplier.getSuppTypeId())
		        .setParameter("country_id", supplier.getCountryId())
		        .setParameter("state_id", supplier.getStateId())
		        .setParameter("city_id", supplier.getCityId())
		        .setParameter("branch_id", supplier.getBranchId())
		        .setParameter("login_user_id", supplier.getLoginUserId())
		        .executeUpdate();

		        transaction.commit();
		    } catch (Exception e) {
		        if (transaction != null) transaction.rollback();
		        e.printStackTrace();
		    } finally {
		        session.close();
		    }
		}
	

}
