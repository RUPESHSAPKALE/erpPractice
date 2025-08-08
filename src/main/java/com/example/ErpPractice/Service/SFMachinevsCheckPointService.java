package com.example.ErpPractice.Service;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.Entity.MachinevsCheckPointEntity;
import com.example.ErpPractice.HibernateUtil.HibernateUtil;

@Service
public class SFMachinevsCheckPointService {
	
	@Autowired
	HibernateUtil hibernateutil;
	
	
//SAVE MACHINE VS CHECK POINT
	
	public void saveMachinevsCheckPoint(MachinevsCheckPointEntity machinevscheckpoint) {
	    SessionFactory sessionFactory = hibernateutil.getSessionFactory(); 
	    Session session = sessionFactory.openSession();
	    org.hibernate.Transaction transaction = null;

	    try {
	        transaction = session.beginTransaction();

	        session.createNativeQuery(
	            "CALL master_machineVsCheckPoint_save(:machine_id, :location, :parameter, :plan_type_id, :schedule_id, :entry_date, :cmp_name, :ip_address, :financial_year, :user_name, :password, :check_point_id, :serial_number)",
	            MachinevsCheckPointEntity.class
	        )
	        .setParameter("machine_id", machinevscheckpoint.getMachine_id())
	        .setParameter("location", machinevscheckpoint.getLocation())
	        .setParameter("parameter", machinevscheckpoint.getParameter())
	        .setParameter("plan_type_id", machinevscheckpoint.getPlan_type_id())
	        .setParameter("schedule_id", machinevscheckpoint.getSchedule_id())
	        .setParameter("entry_date", machinevscheckpoint.getEntry_date())
	        .setParameter("cmp_name", machinevscheckpoint.getCmp_name())
	        .setParameter("ip_address", machinevscheckpoint.getIp_address())
	        .setParameter("financial_year", machinevscheckpoint.getFinancial_year())
	        .setParameter("user_name", machinevscheckpoint.getUser_name())
	        .setParameter("password", machinevscheckpoint.getPassword())
	        .setParameter("check_point_id", machinevscheckpoint.getCheck_point_id())
	        .setParameter("serial_number", machinevscheckpoint.getSerial_number())
	        .executeUpdate();

	        transaction.commit();
	    } catch (Exception e) {
	        if (transaction != null) transaction.rollback();
	        e.printStackTrace();
	    } finally {
	        session.close();
	    }
	}
	
	
	
	
//	GET ALL MACHINE VS CHECKPOINT
	
		public List<MachinevsCheckPointEntity> getAllMachinevsCheckPoints() {
  	    SessionFactory sessionFactory = hibernateutil.getSessionFactory(); // Ensure HibernateUtil has getSessionFactory()

  	    Session session = sessionFactory.openSession();
  	    org.hibernate.Transaction transaction = null;
  	    List<MachinevsCheckPointEntity> machinevscheckpoint = null;

  	    try {
  	        transaction = session.beginTransaction();

  	        
  	      machinevscheckpoint = session.createNativeQuery("CALL master_machineVsCheckPoint_getAll",MachinevsCheckPointEntity.class).getResultList(); 

  	        transaction.commit();
  	    } catch (Exception e) {
  	        if (transaction != null) transaction.rollback();
  	        e.printStackTrace();
  	    } finally {
  	        session.close();
  	    }

  	    return machinevscheckpoint;
  	}
		
		
		
		
		
//		DELETE MACHINE VS CHECKPOINT
		public void deleteMachinevsCheckPoint(int id) {
	  	    SessionFactory sessionFactory = hibernateutil.getSessionFactory(); 

	  	    Session session = sessionFactory.openSession();
	  	    org.hibernate.Transaction transaction = null;
	  	    

	  	    try {
	  	        transaction = session.beginTransaction();
      	        session.createNativeQuery("CALL master_machineVsCheckPoint_deleteByCid( :id)", MachinevsCheckPointEntity.class)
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
		
		
		
//		GET BY ID MACHINE VS CHECK POINT
		
		public MachinevsCheckPointEntity GetByIdMachinevsCheckPoint(Integer id) {
	  	    SessionFactory sessionFactory = hibernateutil.getSessionFactory(); 

	  	    Session session = sessionFactory.openSession();
	  	    org.hibernate.Transaction transaction = null;
	  	  MachinevsCheckPointEntity machinevscheckpoint = null;

	  	    try {
	  	        transaction = session.beginTransaction();

	  	        
	  	      machinevscheckpoint = (MachinevsCheckPointEntity) session.createNativeQuery(" CALL master_machineVsCheckPoint_getById(:id)", MachinevsCheckPointEntity.class)
	  	        .setParameter("id", id)
	  	      .getSingleResult();

	  	        transaction.commit();
	  	    } catch (Exception e) {
	  	        if (transaction != null) transaction.rollback();
	  	        e.printStackTrace();
	  	    } finally {
	  	        session.close();
	  	    }

	  	    return machinevscheckpoint;
	  	}


		

//		UPDATE MACHINE VS CHECK POINT
		
		public void updateMachinevsCheckPoint(Integer id, MachinevsCheckPointEntity machinevscheckpoint) {
		    SessionFactory sessionFactory = hibernateutil.getSessionFactory();
		    Session session = sessionFactory.openSession();
		    Transaction transaction = null;

		    try {
		        transaction = session.beginTransaction();

		        session.createNativeQuery(
		            "CALL master_machineVsCheckPoint_update(:cid, :machine_id, :location, :parameter, :plan_type_id, :schedule_id, :entry_date, :cmp_name, :ip_address, :financial_year, :user_name, :password, :check_point_id, :serial_number)"
		        )
		        .setParameter("cid", id)
		        .setParameter("machine_id", machinevscheckpoint.getMachine_id())
		        .setParameter("location", machinevscheckpoint.getLocation())
		        .setParameter("parameter", machinevscheckpoint.getParameter())
		        .setParameter("plan_type_id", machinevscheckpoint.getPlan_type_id())
		        .setParameter("schedule_id", machinevscheckpoint.getSchedule_id())
		        .setParameter("entry_date", machinevscheckpoint.getEntry_date())
		        .setParameter("cmp_name", machinevscheckpoint.getCmp_name())
		        .setParameter("ip_address", machinevscheckpoint.getIp_address())
		        .setParameter("financial_year", machinevscheckpoint.getFinancial_year())
		        .setParameter("user_name", machinevscheckpoint.getUser_name())
		        .setParameter("password", machinevscheckpoint.getPassword())
		        .setParameter("check_point_id", machinevscheckpoint.getCheck_point_id())
		        .setParameter("serial_number", machinevscheckpoint.getSerial_number())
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
