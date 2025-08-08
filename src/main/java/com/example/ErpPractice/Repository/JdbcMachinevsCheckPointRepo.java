//package com.example.ErpPractice.Repository;
//
//import java.sql.CallableStatement;
//import java.sql.Connection;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Repository;
//
//import com.example.ErpPractice.Entity.MachinevsCheckPointEntity;
//import com.example.ErpPractice.Entity.SupplierMasterEntity;
//
//import jakarta.transaction.Transactional;
//
//@Repository
//public class JdbcMachinevsCheckPointRepo {
//	
//	@Autowired
//    DatabaseManager dm;
//
//    
//	public List<MachinevsCheckPointEntity> getAllMachinevsCheckPoint() {
//	    List<MachinevsCheckPointEntity> machinevscheckpoint = new ArrayList<>();
//
//	    try (Connection conn = dm.getConnection();
//	         CallableStatement stmt = conn.prepareCall("{CALL master_machineVsCheckPoint_getAll()}");
//	         ResultSet rs = stmt.executeQuery()) {
//
//	        while (rs.next()) {
//	            MachinevsCheckPointEntity machine = new MachinevsCheckPointEntity();
//
//	            machine.setCid(rs.getInt("cid"));
//	            machine.setMachine_id(rs.getInt("machine_id"));
//	            machine.setLocation(rs.getString("location"));
//	            machine.setParameter(rs.getString("parameter"));
//	            machine.setPlan_type_id(rs.getInt("plan_type_id"));
//	            machine.setSchedule_id(rs.getInt("schedule_id"));
//	            machine.setEntry_date(rs.getString("entry_date"));
//	            machine.setCmp_name(rs.getString("cmp_name"));
//	            machine.setIp_address(rs.getString("ip_address"));
//	            machine.setFinancial_year(rs.getString("financial_year"));
//	            machine.setUser_name(rs.getString("user_name"));
//	            machine.setPassword(rs.getString("password"));
//	            machine.setCheck_point_id((Integer) rs.getObject("check_point_id"));
//	            machine.setSerial_number(rs.getString("serial_number"));
//
//	            machine.setSchedule_name(rs.getString("schedule_name"));
//	            machine.setPlan_type(rs.getString("plan_type"));
//	            machine.setCheck_point_name(rs.getString("check_point_name"));
//
//	            machinevscheckpoint.add(machine);
//	        }
//
//	    } catch (SQLException e) {
//	        e.printStackTrace(); // Replace with proper logging
//	    }
//
//	    return machinevscheckpoint;
//	}
//
//	
////	GET BY ID MACHINE VS CHEKC POINT
//	
//	public MachinevsCheckPointEntity getByIdMachinevsCheckPoint(int id) {
//	    MachinevsCheckPointEntity machine = null;
//
//	    try (Connection conn = dm.getConnection();
//	         CallableStatement stmt = conn.prepareCall("{CALL master_machineVsCheckPoint_getById(?)}")) {
//
//	        stmt.setInt(1, id);
//
//	        try (ResultSet rs = stmt.executeQuery()) {
//	            if (rs.next()) {
//	                machine = new MachinevsCheckPointEntity();
//
//	                machine.setCid(rs.getInt("cid"));
//		            machine.setMachine_id(rs.getInt("machine_id"));
//		            machine.setLocation(rs.getString("location"));
//		            machine.setParameter(rs.getString("parameter"));
//		            machine.setPlan_type_id(rs.getInt("plan_type_id"));
//		            machine.setSchedule_id(rs.getInt("schedule_id"));
//		            machine.setEntry_date(rs.getString("entry_date"));
//		            machine.setCmp_name(rs.getString("cmp_name"));
//		            machine.setIp_address(rs.getString("ip_address"));
//		            machine.setFinancial_year(rs.getString("financial_year"));
//		            machine.setUser_name(rs.getString("user_name"));
//		            machine.setPassword(rs.getString("password"));
//		            machine.setCheck_point_id((Integer) rs.getObject("check_point_id"));
//		            machine.setSerial_number(rs.getString("serial_number"));
//
//		            machine.setSchedule_name(rs.getString("schedule_name"));
//		            machine.setPlan_type(rs.getString("plan_type"));
//		            machine.setCheck_point_name(rs.getString("check_point_name"));
//	            }
//	        }
//
//	    } catch (SQLException e) {
//	        e.printStackTrace(); // Replace with proper logging
//	    }
//
//	    return machine;
//	}
//
//	
//	//INSERT MACHINE VS CHECK POINT 
//
//	public void insertMachinevsCheckPoint(MachinevsCheckPointEntity machine) {
//	    try (Connection conn = dm.getConnection();
//	         CallableStatement stmt = conn.prepareCall(
//	            "{CALL master_machineVsCheckPoint_save(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}")) {
//
//	        stmt.setInt(1, machine.getMachine_id());
//	        stmt.setString(2, machine.getLocation());
//	        stmt.setString(3, machine.getParameter());
//	        stmt.setInt(4, machine.getPlan_type_id());
//	        stmt.setInt(5, machine.getSchedule_id());
//	        stmt.setString(6, machine.getEntry_date());
//	        stmt.setString(7, machine.getCmp_name());
//	        stmt.setString(8, machine.getIp_address());
//	        stmt.setString(9, machine.getFinancial_year());
//	        stmt.setString(10, machine.getUser_name());
//	        stmt.setString(11, machine.getPassword());
//	        stmt.setObject(12, machine.getCheck_point_id(), java.sql.Types.INTEGER);
//	        stmt.setString(13, machine.getSerial_number());
//
//	        stmt.executeUpdate();
//
//	    } catch (SQLException e) {
//	        e.printStackTrace(); // Use proper logging in production
//	    }
//	}
//    
//    
//
//  //DELETE MACHINE VS CHECK POINT
//
//  @Transactional
//  public void deleteMachinevsCheckpointMaster(Integer id) {
//     
//      try (Connection conn = dm.getConnection();
//           CallableStatement stmt = conn.prepareCall("{CALL master_machineVsCheckPoint_deleteByCid(?)}")) {
//
//          stmt.setLong(1, id);
//          stmt.execute();
//         
//      }
//      catch(SQLException e)
//      {
//      	e.printStackTrace();
//      }
//      } 
//
//  
//  
////UPDATE MACHINE VS CHECK POINT BY ID
//
//  @Transactional
//  public void updateMachinevsCheckpoint(int id, MachinevsCheckPointEntity entity) {
//      try (Connection conn = dm.getConnection();
//           CallableStatement stmt = conn.prepareCall(
//               "{CALL master_machineVsCheckPoint_update(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}")) {
//
//          stmt.setInt(1, id);
//          stmt.setInt(2, entity.getMachine_id());
//          stmt.setString(3, entity.getLocation());
//          stmt.setString(4, entity.getParameter());
//          stmt.setInt(5, entity.getPlan_type_id());
//          stmt.setInt(6, entity.getSchedule_id());
//          stmt.setString(7, entity.getEntry_date());
//          stmt.setString(8, entity.getCmp_name());
//          stmt.setString(9, entity.getIp_address());
//          stmt.setString(10, entity.getFinancial_year());
//          stmt.setString(11, entity.getUser_name());
//          stmt.setString(12, entity.getPassword());
//          stmt.setInt(13, entity.getCheck_point_id());
//          stmt.setString(14, entity.getSerial_number());
//
//          stmt.execute();
//
//      } catch (SQLException e) {
//          e.printStackTrace();
//      }
//  }
//
//
//
//}
