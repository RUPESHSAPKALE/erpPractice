package com.example.ErpPractice.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.ErpPractice.Entity.AdminLoginUserMasterEntity;

@Repository
public interface JapAdminLoginUserMaster extends JpaRepository<AdminLoginUserMasterEntity, Integer>
{
	
	@Query(value = "CALL admin_login_user_master_getAll()",nativeQuery=true)
	List<AdminLoginUserMasterEntity> getAllJpaAdminLoginUserMaster();

}
