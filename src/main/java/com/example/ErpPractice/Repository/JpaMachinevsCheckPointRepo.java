package com.example.ErpPractice.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.ErpPractice.Entity.MachinevsCheckPointEntity;

import jakarta.transaction.Transactional;

@Repository
public interface JpaMachinevsCheckPointRepo extends JpaRepository<MachinevsCheckPointEntity , Integer> {

	
	
	@Query(value = "CALL master_machineVsCheckPoint_getAll()",nativeQuery=true)
	List<MachinevsCheckPointEntity> getAllJpaMachinevsCheckPoint();
	
	
	@Modifying
	@Transactional
	@Query(value = "CALL master_machineVsCheckPoint_save(:machine_id, :location, :parameter, :plan_type_id, :schedule_id, :entry_date, :cmp_name, :ip_address, :financial_year, :user_name, :password, :check_point_id, :serial_number)", nativeQuery = true)
	void saveJpaMachinevsCheckPoint(
	    @Param("machine_id") int machine_id,
	    @Param("location") String location,
	    @Param("parameter") String parameter,
	    @Param("plan_type_id") int plan_type_id,
	    @Param("schedule_id") int schedule_id,
	    @Param("entry_date") String entry_date,
	    @Param("cmp_name") String cmp_name,
	    @Param("ip_address") String ip_address,
	    @Param("financial_year") String financial_year,
	    @Param("user_name") String user_name,
	    @Param("password") String password,
	    @Param("check_point_id") int check_point_id,
	    @Param("serial_number") String serial_number
	);



	
	@Query(value = "CALL master_machineVsCheckPoint_getById(:id)", nativeQuery = true)
	MachinevsCheckPointEntity getByIdMachinevsCheckPoint(@Param("id") Integer id);
	
	
	@Transactional
	@Modifying
	@Query(value = "CALL master_machineVsCheckPoint_deleteByCid(:id)", nativeQuery = true)
	void deleteByIdMachinevsCheckPoint(@Param("id") Integer id);
	

	


	@Transactional
	@Modifying
	@Query(value = "CALL master_machineVsCheckPoint_update(:cid, :machine_id, :location, :parameter, :plan_type_id, :schedule_id, :entry_date, :cmp_name, :ip_address, :financial_year, :user_name, :password, :check_point_id, :serial_number)", nativeQuery = true)
	void updateMachinevsCheckPoint(
	    @Param("cid") int cid,
	    @Param("machine_id") int machine_id,
	    @Param("location") String location,
	    @Param("parameter") String parameter,
	    @Param("plan_type_id") int plan_type_id,
	    @Param("schedule_id") int schedule_id,
	    @Param("entry_date") String entry_date,
	    @Param("cmp_name") String cmp_name,
	    @Param("ip_address") String ip_address,
	    @Param("financial_year") String financial_year,
	    @Param("user_name") String user_name,
	    @Param("password") String password,
	    @Param("check_point_id") int check_point_id,
	    @Param("serial_number") String serial_number
	);



}
