//package com.example.ErpPractice.Service;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.example.ErpPractice.Entity.MachinevsCheckPointEntity;
//import com.example.ErpPractice.Entity.SupplierMasterEntity;
//import com.example.ErpPractice.Repository.JdbcMachinevsCheckPointRepo;
//
//@Service
//public class JdbcMachinevsCheckPointService {
//	
//	@Autowired
//	JdbcMachinevsCheckPointRepo jmcp;
//	
//	public List<MachinevsCheckPointEntity> getAll()
//	{
//		return jmcp.getAllMachinevsCheckPoint();
//}
//	
//	
//	public MachinevsCheckPointEntity getById(Integer id)
//	{
//		return jmcp.getByIdMachinevsCheckPoint(id);
//	}
//	
//	
//	public void saveMachinevsCheckPoint(MachinevsCheckPointEntity machinevscheckpoint)
//	{
//		jmcp.insertMachinevsCheckPoint(machinevscheckpoint);
//	}
//	
//	
//	public void deleteMachinevsCheckPoint(Integer id)
//	{
//		jmcp.deleteMachinevsCheckpointMaster(id);
//	}
//	
//	public void updateMachinevsCheckPoint(Integer id , MachinevsCheckPointEntity machinevscheckpoint)
//	{
//		jmcp.updateMachinevsCheckpoint(id, machinevscheckpoint);
//	}
//
//}
