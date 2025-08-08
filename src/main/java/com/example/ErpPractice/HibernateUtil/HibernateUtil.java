package com.example.ErpPractice.HibernateUtil;

import org.hibernate.SessionFactory;

import org.hibernate.cfg.Configuration;
import org.springframework.stereotype.Component;

import com.example.ErpPractice.Entity.ItemMasterEntity;

@Component
public class HibernateUtil {
	
	
		
				public HibernateUtil() {
				super();
			}
				
			static SessionFactory sessionFactory = new Configuration()
					.configure()
					.addAnnotatedClass(ItemMasterEntity.class)
					.buildSessionFactory();
			
			public static SessionFactory getSessionFactory()
			{
				return sessionFactory;
			}
		}



