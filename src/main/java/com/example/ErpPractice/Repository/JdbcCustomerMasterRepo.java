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
//import com.example.ErpPractice.Entity.CustomerMasterEntity;
//
//
//import jakarta.transaction.Transactional;
//
//@Repository
//public class JdbcCustomerMasterRepo {
//	
//@Autowired	
//DatabaseManager dm;
//	
////	
////	GET ALL CUSTOMER MASTER
//	
//public List<CustomerMasterEntity> getAllCustomerMaster() {
//    List<CustomerMasterEntity> customers = new ArrayList<>();
//    try (Connection conn = dm.getConnection();
//         CallableStatement stmt = conn.prepareCall("{CALL master_customer_master_getAll()}");
//         ResultSet rs = stmt.executeQuery()) {
//
//        while (rs.next()) {
//            CustomerMasterEntity customer = new CustomerMasterEntity();
//
//            customer.setId(rs.getInt("id"));
//            customer.setCustCode(rs.getString("cust_code"));
//            customer.setCustName(rs.getString("cust_name"));
//            customer.setContactPerson(rs.getString("contact_person"));
//            customer.setBranch(rs.getString("branch"));
//            customer.setAddress1(rs.getString("address1"));
//            customer.setAddress2(rs.getString("address2"));
//            customer.setPinCode(rs.getInt("pin_code"));
//            customer.setEmailId(rs.getString("email_id"));
//            customer.setTelephone(rs.getLong("telephone"));
//            customer.setMobile(rs.getLong("mobile"));
//            customer.setFax(rs.getString("fax"));
//            customer.setWebsite(rs.getString("website"));
//            customer.setGstIn(rs.getString("gst_in"));
//            customer.setRemarks(rs.getString("remarks"));
//            customer.setUsername(rs.getString("username"));
//            customer.setLoginBranch(rs.getString("login_branch"));
//            customer.setSystemEntryDate(rs.getString("system_entry_date")); // if you store as String, else convert to Date
//            customer.setCustomerTypeId(rs.getInt("customer_type_id"));
//            customer.setCityId(rs.getInt("city_id"));
//            customer.setStateId(rs.getInt("state_id"));
//            customer.setCountryId(rs.getInt("country_id"));
//            customer.setBranchId(rs.getInt("branch_id"));
//            customer.setLoginUserId(rs.getInt("login_user_id"));
//
//            customers.add(customer);
//        }
//    } catch (SQLException e) {
//        e.printStackTrace(); // Replace with proper logging
//    }
//    return customers;
//}
//
//
////GET BY ID CUSTOMER MASTER
//
//public CustomerMasterEntity getByIdCustomer(int id) {
//    CustomerMasterEntity customer = null;
//    try (Connection conn = dm.getConnection();
//         CallableStatement stmt = conn.prepareCall("{CALL master_customer_master_getById(?)}")) {
//
//        stmt.setInt(1, id);
//        try (ResultSet rs = stmt.executeQuery()) {
//            if (rs.next()) {
//                customer = new CustomerMasterEntity();
//
//                customer.setId(rs.getInt("id"));
//                customer.setCustCode(rs.getString("cust_code"));
//                customer.setCustName(rs.getString("cust_name"));
//                customer.setContactPerson(rs.getString("contact_person"));
//                customer.setBranch(rs.getString("branch"));
//                customer.setAddress1(rs.getString("address1"));
//                customer.setAddress2(rs.getString("address2"));
//                customer.setPinCode(rs.getInt("pin_code"));
//                customer.setEmailId(rs.getString("email_id"));
//                customer.setTelephone(rs.getLong("telephone"));
//                customer.setMobile(rs.getLong("mobile"));
//                customer.setFax(rs.getString("fax"));
//                customer.setWebsite(rs.getString("website"));
//                customer.setGstIn(rs.getString("gst_in"));
//                customer.setRemarks(rs.getString("remarks"));
//                customer.setUsername(rs.getString("username"));
//                customer.setLoginBranch(rs.getString("login_branch"));
//                customer.setSystemEntryDate(rs.getString("system_entry_date")); // or convert to Date if needed
//                customer.setCustomerTypeId(rs.getInt("customer_type_id"));
//                customer.setCityId(rs.getInt("city_id"));
//                customer.setStateId(rs.getInt("state_id"));
//                customer.setCountryId(rs.getInt("country_id"));
//                customer.setBranchId(rs.getInt("branch_id"));
//                customer.setLoginUserId(rs.getInt("login_user_id"));
//            }
//        }
//    } catch (SQLException e) {
//        e.printStackTrace(); // Replace with logger in production
//    }
//    return customer;
//}
//
//
//
////INSERT CUSTOMER MASTER DATA
//
//public void insert(CustomerMasterEntity customer) {
//    try (Connection conn = dm.getConnection();
//         CallableStatement stmt = conn.prepareCall(
//            "{CALL master_customer_master_save( ? ,?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}")) {
//
//    	stmt.setString(1, customer.getCustCode());
//        stmt.setString(2, customer.getCustName());
//        stmt.setString(3, customer.getContactPerson());
//        stmt.setString(4, customer.getBranch());
//        stmt.setString(5, customer.getAddress1());
//        stmt.setString(6, customer.getAddress2());
//        stmt.setInt(7, customer.getPinCode());
//        stmt.setString(8, customer.getEmailId());
//        stmt.setLong(9, customer.getTelephone());
//        stmt.setLong(10, customer.getMobile());
//        stmt.setString(11, customer.getFax());
//        stmt.setString(12, customer.getWebsite());
//        stmt.setString(13, customer.getGstIn());
//        stmt.setString(14, customer.getRemarks());
//        stmt.setString(15, customer.getUsername());
//        stmt.setString(16, customer.getLoginBranch());
//        stmt.setString(17, customer.getSystemEntryDate()); // If you store as string. If using Timestamp → convert it.
//        stmt.setInt(18, customer.getCustomerTypeId());
//        stmt.setInt(18, customer.getCityId());
//        stmt.setInt(19, customer.getStateId());
//        stmt.setInt(20, customer.getCountryId());
//        stmt.setInt(21, customer.getBranchId());
//        stmt.setInt(22, customer.getLoginUserId());
//
//        stmt.executeUpdate();
//    } catch (SQLException e) {
//        e.printStackTrace(); // Replace with proper logging
//    }
//}
//
//
//
//
//
////DELETE CUSTOMER MASTER
//
//
//@Transactional
//public void delete(Integer id) {
//   
//    try (Connection conn = dm.getConnection();
//         CallableStatement stmt = conn.prepareCall("{CALL master_customer_master_deleteById(?)}")) {
//
//        stmt.setLong(1, id);
//        stmt.execute();
//       
//    }
//    catch(SQLException e)
//    {
//    	e.printStackTrace();
//    }
//    } 
//
//
//
////UPDATE CUSTOMER MASTER BY ID
//
//@Transactional
//public void update(int id, CustomerMasterEntity customer) {
//    try (Connection conn = dm.getConnection();
//         CallableStatement stmt = conn.prepareCall(
//             "{CALL master_customer_master_update(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? ,? ,?)}")) {
//
//        stmt.setInt(1, id); 
//
//        stmt.setString(2, customer.getCustCode());
//        stmt.setString(3, customer.getCustName());
//        stmt.setString(4, customer.getContactPerson());
//        stmt.setString(5, customer.getBranch());
//        stmt.setString(6, customer.getAddress1());
//        stmt.setString(7, customer.getAddress2());
//        stmt.setInt(8, customer.getPinCode());
//        stmt.setString(9, customer.getEmailId());
//        stmt.setLong(10, customer.getTelephone());
//        stmt.setLong(11, customer.getMobile());
//        stmt.setString(12, customer.getFax());
//        stmt.setString(13, customer.getWebsite());
//        stmt.setString(14, customer.getGstIn());
//        stmt.setString(15, customer.getRemarks());
//        stmt.setString(16, customer.getUsername());
//        stmt.setString(17, customer.getLoginBranch());
//        stmt.setString(18, customer.getSystemEntryDate()); 
//        stmt.setInt(19, customer.getCustomerTypeId());
//        stmt.setInt(20, customer.getCityId());
//        stmt.setInt(21, customer.getStateId());
//        stmt.setInt(22, customer.getCountryId());
//         stmt.setInt(23, customer.getBranchId());
//         stmt.setInt(24, customer.getLoginUserId());
//
//        stmt.execute();
//
//    } catch (SQLException e) {
//        e.printStackTrace(); 
//    }
//}
//
//
//
//
//}
