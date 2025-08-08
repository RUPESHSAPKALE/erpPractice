package com.example.ErpPractice.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.ErpPractice.Entity.AdminBranchMasterEntity;

public interface JpaAdminBranchMasterRepo extends JpaRepository<AdminBranchMasterEntity , Integer> {
	
	
	@Query(value = "SELECT * FROM admin_branch_master", nativeQuery = true)
	List<AdminBranchMasterEntity> getAllJpaAdminBranchMaster();



}