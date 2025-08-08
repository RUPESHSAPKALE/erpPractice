package com.example.ErpPractice.Repository;


import com.example.ErpPractice.Entity.SupplierMasterEntity;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class JdbcSupplierMasterRepo {

	@Autowired
    DatabaseManager dm;

    

	public List<SupplierMasterEntity> getAllSupplierMaster() {
	    List<SupplierMasterEntity> suppliers = new ArrayList<>();

	    try (Connection conn = dm.getConnection();
	         CallableStatement stmt = conn.prepareCall("{CALL master_supplier_master_getAll()}");
	         ResultSet rs = stmt.executeQuery()) {

	        while (rs.next()) {
	            SupplierMasterEntity supplier = new SupplierMasterEntity();

	            supplier.setId(rs.getInt("id"));
	            supplier.setSuppCode(rs.getString("supp_code"));
	            supplier.setSuppName(rs.getString("supp_name"));
	            supplier.setContactPerson(rs.getString("contact_person"));
	            supplier.setBranch(rs.getString("branch"));
	            supplier.setAddress1(rs.getString("address1"));
	            supplier.setAddress2(rs.getString("address2"));
	            supplier.setPinCode(rs.getInt("pin_code"));
	            supplier.setEmailId(rs.getString("email_id"));
	            supplier.setTelephone(rs.getLong("telephone"));
	            supplier.setMobile(rs.getLong("mobile"));
	            supplier.setFax(rs.getString("fax"));
	            supplier.setWebsite(rs.getString("website"));
	            supplier.setGstIn(rs.getString("gst_in"));
	            supplier.setRemarks(rs.getString("remarks"));
	            supplier.setUsername(rs.getString("username"));
	            supplier.setLoginBranch(rs.getString("login_branch"));
	            supplier.setSystemEntryDate(rs.getString("system_entry_date"));
	            supplier.setSuppTypeId(rs.getInt("supp_type_id"));
	            supplier.setCountryId(rs.getInt("country_id"));
	            supplier.setStateId(rs.getInt("state_id"));
	            supplier.setCityId(rs.getInt("city_id"));
	            supplier.setBranchId(rs.getInt("branch_id"));
	            supplier.setLoginUserId(rs.getInt("login_user_id"));

	            // Set the joined display data from the stored procedure
	            supplier.setCountryName(rs.getString("country_name"));
	            supplier.setStateName(rs.getString("state_name"));
	            supplier.setCityName(rs.getString("city_name"));
	            supplier.setBranchName(rs.getString("branch_name"));
	            supplier.setLoginUserName(rs.getString("user_name"));
	            supplier.setSuppType(rs.getString("supp_type"));

	            suppliers.add(supplier);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace(); // Replace with proper logging
	    }

	    return suppliers;
	}
    
    
//	GET BY ID SUPPLIER MASTER
	
	public SupplierMasterEntity getByIdSupplierMaster(int id) {
	    SupplierMasterEntity supplier = null;

	    try (Connection conn = dm.getConnection();
	         CallableStatement stmt = conn.prepareCall("{CALL master_supplier_master_getById(?)}")) {

	        stmt.setInt(1, id);

	        try (ResultSet rs = stmt.executeQuery()) {
	            if (rs.next()) {
	                supplier = new SupplierMasterEntity();

	                supplier.setId(rs.getInt("id"));
	                supplier.setSuppCode(rs.getString("supp_code"));
	                supplier.setSuppName(rs.getString("supp_name"));
	                supplier.setContactPerson(rs.getString("contact_person"));
	                supplier.setBranch(rs.getString("branch"));
	                supplier.setAddress1(rs.getString("address1"));
	                supplier.setAddress2(rs.getString("address2"));
	                supplier.setPinCode(rs.getInt("pin_code"));
	                supplier.setEmailId(rs.getString("email_id"));
	                supplier.setTelephone(rs.getLong("telephone"));
	                supplier.setMobile(rs.getLong("mobile"));
	                supplier.setFax(rs.getString("fax"));
	                supplier.setWebsite(rs.getString("website"));
	                supplier.setGstIn(rs.getString("gst_in"));
	                supplier.setRemarks(rs.getString("remarks"));
	                supplier.setUsername(rs.getString("username"));
	                supplier.setLoginBranch(rs.getString("login_branch"));
	                supplier.setSystemEntryDate(rs.getString("system_entry_date"));
	                supplier.setSuppTypeId(rs.getInt("supp_type_id"));
	                supplier.setCountryId(rs.getInt("country_id"));
	                supplier.setStateId(rs.getInt("state_id"));
	                supplier.setCityId(rs.getInt("city_id"));
	                supplier.setBranchId(rs.getInt("branch_id"));
	                supplier.setLoginUserId(rs.getInt("login_user_id"));

	                // Additional joined fields
	                supplier.setCountryName(rs.getString("country_name"));
	                supplier.setStateName(rs.getString("state_name"));
	                supplier.setCityName(rs.getString("city_name"));
	                supplier.setBranchName(rs.getString("branch_name"));
	                supplier.setLoginUserName(rs.getString("user_name"));
	                supplier.setSuppType(rs.getString("supp_type"));
	            }
	        }

	    } catch (SQLException e) {
	        e.printStackTrace(); // Replace with logging if needed
	    }

	    return supplier;
	}

    
  //INSERT SUPPLIER MASTER DATA

    public void insertSupplierMaster(SupplierMasterEntity supplier) {
        try (Connection conn = dm.getConnection();
             CallableStatement stmt = conn.prepareCall(
                "{CALL master_supplier_master_save( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}")) {

           
        	stmt.setString(1, supplier.getSuppName());
        	stmt.setString(2, supplier.getContactPerson());
        	stmt.setString(3, supplier.getBranch());
        	stmt.setString(4, supplier.getAddress1());
        	stmt.setString(5, supplier.getAddress2());
        	stmt.setInt(6, supplier.getPinCode());
        	stmt.setString(7, supplier.getEmailId());
        	stmt.setLong(8, supplier.getTelephone());
        	stmt.setLong(9, supplier.getMobile());
        	stmt.setString(10, supplier.getFax());
        	stmt.setString(11, supplier.getWebsite());
        	stmt.setString(12, supplier.getGstIn());
        	stmt.setString(13, supplier.getRemarks());
        	stmt.setString(14, supplier.getUsername());
        	stmt.setString(15, supplier.getLoginBranch());
        	stmt.setString(16, supplier.getSystemEntryDate());
        	stmt.setInt(17, supplier.getSuppTypeId());
        	stmt.setInt(18, supplier.getCountryId());
        	stmt.setInt(19, supplier.getStateId());
        	stmt.setInt(20, supplier.getCityId());
        	stmt.setInt(21, supplier.getBranchId());
        	stmt.setInt(22, supplier.getLoginUserId());


            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace(); // Use proper logging in production
        }
    }
    
    

  //DELETE SUPPLIER MASTER


  @Transactional
  public void deleteSupplierMaster(Integer id) {
     
      try (Connection conn = dm.getConnection();
           CallableStatement stmt = conn.prepareCall("{CALL master_supplier_master_deleteById(?)}")) {

          stmt.setLong(1, id);
          stmt.execute();
         
      }
      catch(SQLException e)
      {
      	e.printStackTrace();
      }
      } 
  
  
//UPDATE SUPPLIER MASTER BY ID

  @Transactional
  public void updateSupplierMaster(int id, SupplierMasterEntity supplier) {
      try (Connection conn = dm.getConnection();
           CallableStatement stmt = conn.prepareCall(
               "{CALL master_supplier_master_update(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}")) {

    	  stmt.setInt(1, id);
    	  stmt.setString(2, supplier.getSuppCode());
    	  stmt.setString(3, supplier.getSuppName());
    	  stmt.setString(4, supplier.getContactPerson());
    	  stmt.setString(5, supplier.getBranch());
    	  stmt.setString(6, supplier.getAddress1());
    	  stmt.setString(7, supplier.getAddress2());
    	  stmt.setInt(8, supplier.getPinCode());
    	  stmt.setString(9, supplier.getEmailId());
    	  stmt.setLong(10, supplier.getTelephone());
    	  stmt.setLong(11, supplier.getMobile());
    	  stmt.setString(12, supplier.getFax());
    	  stmt.setString(13, supplier.getWebsite());
    	  stmt.setString(14, supplier.getGstIn());
    	  stmt.setString(15, supplier.getRemarks());
    	  stmt.setString(16, supplier.getUsername());
    	  stmt.setString(17, supplier.getLoginBranch());
    	  stmt.setString(18, supplier.getSystemEntryDate());
    	  stmt.setInt(19, supplier.getSuppTypeId());
    	  stmt.setInt(20, supplier.getCountryId());
    	  stmt.setInt(21, supplier.getStateId());
    	  stmt.setInt(22, supplier.getCityId());
    	  stmt.setInt(23, supplier.getBranchId());
    	  stmt.setInt(24, supplier.getLoginUserId());

          stmt.execute();

      } catch (SQLException e) {
          e.printStackTrace();
      }
  }



}
