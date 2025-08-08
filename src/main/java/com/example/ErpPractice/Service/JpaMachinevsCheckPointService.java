package com.example.ErpPractice.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.Entity.MachinevsCheckPointEntity;
import com.example.ErpPractice.Repository.JpaMachinevsCheckPointRepo;

@Service
public class JpaMachinevsCheckPointService {
	
	@Autowired
	JpaMachinevsCheckPointRepo jmcp;
	
	public List<MachinevsCheckPointEntity> getAllSupplierMaster()
	{
		return jmcp.getAllJpaMachinevsCheckPoint();
	}
	
	
	public void saveMachinevsCheckPoint(MachinevsCheckPointEntity MCPEntity) {
		jmcp.saveJpaMachinevsCheckPoint(
			MCPEntity.getMachine_id(),
			MCPEntity.getLocation(),
			MCPEntity.getParameter(),
			MCPEntity.getPlan_type_id(),
			MCPEntity.getSchedule_id(),
			MCPEntity.getEntry_date(),
			MCPEntity.getCmp_name(),
			MCPEntity.getIp_address(),
			MCPEntity.getFinancial_year(),
			MCPEntity.getUser_name(),
			MCPEntity.getPassword(),
			MCPEntity.getCheck_point_id(),
			MCPEntity.getSerial_number()
		);
	}


	
	public MachinevsCheckPointEntity getByIdMachinevsCheckPoint(Integer id)
	{
		return jmcp.getByIdMachinevsCheckPoint(id);
		
	}
	

	public void deleteMachinevsCheckPoint(Integer id)
	{
		jmcp.deleteByIdMachinevsCheckPoint(id);
	}

	
	public void updateMachinevsCheckPoint(Integer id, MachinevsCheckPointEntity machinevscheckpointEntity) {
	    jmcp.updateMachinevsCheckPoint(
	        id, // cid
	        machinevscheckpointEntity.getMachine_id(),
	        machinevscheckpointEntity.getLocation(),
	        machinevscheckpointEntity.getParameter(),
	        machinevscheckpointEntity.getPlan_type_id(),
	        machinevscheckpointEntity.getSchedule_id(),
	        machinevscheckpointEntity.getEntry_date(),
	        machinevscheckpointEntity.getCmp_name(),
	        machinevscheckpointEntity.getIp_address(),
	        machinevscheckpointEntity.getFinancial_year(),
	        machinevscheckpointEntity.getUser_name(),
	        machinevscheckpointEntity.getPassword(),
	        machinevscheckpointEntity.getCheck_point_id(),
	        machinevscheckpointEntity.getSerial_number()
	    );
	}




}
