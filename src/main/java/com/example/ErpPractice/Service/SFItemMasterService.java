package com.example.ErpPractice.Service;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.Entity.ItemMasterEntity;
import com.example.ErpPractice.HibernateUtil.HibernateUtil;


@Service
public class SFItemMasterService {
	
	@Autowired
	HibernateUtil hibernateutil;
	
	
	
	
//	SAVE ITEM MASTER
	
	public void saveItemMaster(ItemMasterEntity item) {
	    SessionFactory sessionFactory = hibernateutil.getSessionFactory(); 
	    Session session = sessionFactory.openSession();
	    org.hibernate.Transaction transaction = null;

	    try {
	        transaction = session.beginTransaction();

	        session.createNativeQuery("CALL master_item_master_save( :item_name, :material, :item_type, :item_sub_type, :hsn_code, :gst_rate, :purchase_cost, :selling_price, :username, :login_branch, :system_entry_date, :raw_material, :sub_category_id, :manufacturer_id, :colour_id, :unit_id, :branch_id, :category_id, :drawing_no, :specification)", ItemMasterEntity.class)
	            .setParameter("item_name", item.getItem_name())
	            .setParameter("material", item.getMaterial())
	            .setParameter("item_type", item.getItem_type())
	            .setParameter("item_sub_type", item.getItem_sub_type())
	            .setParameter("hsn_code", item.getHsn_code())
	            .setParameter("gst_rate", item.getGst_rate())
	            .setParameter("purchase_cost", item.getPurchase_cost())
	            .setParameter("selling_price", item.getSelling_price())
	            .setParameter("username", item.getUsername())
	            .setParameter("login_branch", item.getLogin_branch())
	            .setParameter("system_entry_date", item.getSystem_entry_date())
	            .setParameter("raw_material", item.getRaw_material())
	            .setParameter("sub_category_id", item.getSub_category_id())
	            .setParameter("manufacturer_id", item.getManufacturer_id())
	            .setParameter("colour_id", item.getColour_id())
	            .setParameter("unit_id", item.getUnit_id())
	            .setParameter("branch_id", item.getBranch_id())
	            .setParameter("category_id", item.getCategory_id())
	            .setParameter("drawing_no", item.getDrawing_no())
	            .setParameter("specification", item.getSpecification())
	            .executeUpdate();

	        transaction.commit();
	    } catch (Exception e) {
	        if (transaction != null) transaction.rollback();
	        e.printStackTrace();
	    } finally {
	        session.close();
	    }
	}

	
	
//	GET ALL ITEM MASTER
	
		public List<ItemMasterEntity> getAllItemMaster() {
  	    SessionFactory sessionFactory = hibernateutil.getSessionFactory(); // Ensure HibernateUtil has getSessionFactory()

  	    Session session = sessionFactory.openSession();
  	    org.hibernate.Transaction transaction = null;
  	    List<ItemMasterEntity> itemmaster = null;

  	    try {
  	        transaction = session.beginTransaction();

  	        
  	      itemmaster = session.createNativeQuery("CALL master_item_master_getAll",ItemMasterEntity.class).getResultList(); //Entity User andquery (From User) must be same

  	        transaction.commit();
  	    } catch (Exception e) {
  	        if (transaction != null) transaction.rollback();
  	        e.printStackTrace();
  	    } finally {
  	        session.close();
  	    }

  	    return itemmaster;
  	}
		
		
		
//		DELETE ITEM MASTER	
		public void deleteSupplierMaster(int id) {
	  	    SessionFactory sessionFactory = hibernateutil.getSessionFactory(); 

	  	    Session session = sessionFactory.openSession();
	  	    org.hibernate.Transaction transaction = null;
	  	    

	  	    try {
	  	        transaction = session.beginTransaction();

	  	        
	  	        session.createNativeQuery("CALL master_item_master_deleteById( :id)", ItemMasterEntity.class)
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
		
		
		
//		GET BY ID ITEM MASTER
		
		public ItemMasterEntity GetByIdItemMaster(Long id) {
	  	    SessionFactory sessionFactory = hibernateutil.getSessionFactory(); 

	  	    Session session = sessionFactory.openSession();
	  	    org.hibernate.Transaction transaction = null;
	  	   ItemMasterEntity itemmasterentity = null;

	  	    try {
	  	        transaction = session.beginTransaction();

	  	        
	  	      itemmasterentity = (ItemMasterEntity) session.createNativeQuery(" CALL master_item_master_getById(:id)", ItemMasterEntity.class)
	  	        .setParameter("id", id)
	  	      .getSingleResult();

	  	        transaction.commit();
	  	    } catch (Exception e) {
	  	        if (transaction != null) transaction.rollback();
	  	        e.printStackTrace();
	  	    } finally {
	  	        session.close();
	  	    }

	  	    return itemmasterentity;
	  	}
	  	
		
		
//		UPDATE  ITEM MASTER
		
		public void updateItemMaster(ItemMasterEntity item) {
		    SessionFactory sessionFactory = hibernateutil.getSessionFactory();
		    Session session = sessionFactory.openSession();
		    Transaction transaction = null;

		    try {
		        transaction = session.beginTransaction();

		        session.createNativeQuery(
		            "CALL master_item_master_update(:p_id, :p_branch_id, :p_category_id, :p_colour_id, :p_drawing_no, " +
		            ":p_gst_rate, :p_hsn_code, :p_item_code, :p_item_name, :p_item_sub_type, :p_item_type, " +
		            ":p_login_branch, :p_manufacturer_id, :p_material, :p_purchase_cost, :p_raw_material, " +
		            ":p_selling_price, :p_specification, :p_sub_category_id, :p_system_entry_date, " +
		            ":p_unit_id, :p_username)",ItemMasterEntity.class)
		        
		        .setParameter("p_id", item.getId())
		        .setParameter("p_branch_id", item.getBranch_id())
		        .setParameter("p_category_id", item.getCategory_id())
		        .setParameter("p_colour_id", item.getColour_id())
		        .setParameter("p_drawing_no", item.getDrawing_no())
		        .setParameter("p_gst_rate", item.getGst_rate())
		        .setParameter("p_hsn_code", item.getHsn_code())
		        .setParameter("p_item_code", item.getItem_code())
		        .setParameter("p_item_name", item.getItem_name())
		        .setParameter("p_item_sub_type", item.getItem_sub_type())
		        .setParameter("p_item_type", item.getItem_type())
		        .setParameter("p_login_branch", item.getLogin_branch())
		        .setParameter("p_manufacturer_id", item.getManufacturer_id())
		        .setParameter("p_material", item.getMaterial())
		        .setParameter("p_purchase_cost", item.getPurchase_cost())
		        .setParameter("p_raw_material", item.getRaw_material())
		        .setParameter("p_selling_price", item.getSelling_price())
		        .setParameter("p_specification", item.getSpecification())
		        .setParameter("p_sub_category_id", item.getSub_category_id())
		        .setParameter("p_system_entry_date", item.getSystem_entry_date())
		        .setParameter("p_unit_id", item.getUnit_id())
		        .setParameter("p_username", item.getUsername())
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
