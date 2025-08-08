package com.example.ErpPractice.Repository;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.ErpPractice.Entity.ItemMasterEntity;

import jakarta.transaction.Transactional;

@Repository
public class JdbcItemMasterRepo {
	
	@Autowired
	DatabaseManager dm;
	
	
//	GET ALL ITEM MASTER
	
	public List<ItemMasterEntity> getAll() {
	    List<ItemMasterEntity> items = new ArrayList<>();
	    try (Connection conn = dm.getConnection();
	         CallableStatement stmt = conn.prepareCall("{CALL master_item_master_getAll()}");
	         ResultSet rs = stmt.executeQuery()) {

	        while (rs.next()) {
	            ItemMasterEntity item = new ItemMasterEntity();

	            item.setId(rs.getInt("id"));
	            item.setItem_code(rs.getString("item_code"));
	            item.setItem_name(rs.getString("item_name"));
	            item.setMaterial(rs.getString("material"));
	            item.setItem_type(rs.getString("item_type"));
	            item.setItem_sub_type(rs.getString("item_sub_type"));
	            item.setHsn_code(rs.getString("hsn_code"));
	            item.setGst_rate(rs.getDouble("gst_rate"));
	            item.setPurchase_cost(rs.getDouble("purchase_cost"));
	            item.setSelling_price(rs.getDouble("selling_price"));
	            item.setUsername(rs.getString("username"));
	            item.setLogin_branch(rs.getString("login_branch"));
	            item.setSystem_entry_date(rs.getString("system_entry_date"));
	            item.setRaw_material(rs.getString("raw_material"));
	            item.setSub_category_id(rs.getInt("sub_category_id"));
	            item.setManufacturer_id(rs.getInt("manufacturer_id"));
	            item.setColour_id(rs.getInt("colour_id"));
	            item.setUnit_id(rs.getInt("unit_id"));
	            item.setBranch_id(rs.getInt("branch_id"));
	            item.setCategory_id(rs.getInt("category_id"));
	            item.setDrawing_no(rs.getString("drawing_no"));
	            item.setSpecification(rs.getString("specification"));

	            items.add(item);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace(); // Replace with proper logging
	    }
	    return items;
	}
	
	
//	GET BY ID ITEM MASTER
	
	public ItemMasterEntity getByIdItemMaster(int id) {
	    ItemMasterEntity item = null;
	    try (Connection conn = dm.getConnection();
	         CallableStatement stmt = conn.prepareCall("{CALL master_item_master_getById(?)}")) {

	        stmt.setInt(1, id);
	        try (ResultSet rs = stmt.executeQuery()) {
	            if (rs.next()) {
	                item = new ItemMasterEntity();
	                item.setId(rs.getInt("id"));
	                item.setItem_code(rs.getString("item_code"));
	                item.setItem_name(rs.getString("item_name"));
	                item.setMaterial(rs.getString("material"));
	                item.setItem_type(rs.getString("item_type"));
	                item.setItem_sub_type(rs.getString("item_sub_type"));
	                item.setHsn_code(rs.getString("hsn_code"));
	                item.setGst_rate(rs.getDouble("gst_rate"));
	                item.setPurchase_cost(rs.getDouble("purchase_cost"));
	                item.setSelling_price(rs.getDouble("selling_price"));
	                item.setUsername(rs.getString("username"));
	                item.setLogin_branch(rs.getString("login_branch"));
	                item.setSystem_entry_date(rs.getString("system_entry_date"));
	                item.setRaw_material(rs.getString("raw_material"));
	                item.setSub_category_id(rs.getInt("sub_category_id"));
	                item.setManufacturer_id(rs.getInt("manufacturer_id"));
	                item.setColour_id(rs.getInt("colour_id"));
	                item.setUnit_id(rs.getInt("unit_id"));
	                item.setBranch_id(rs.getInt("branch_id"));
	                item.setCategory_id(rs.getInt("category_id"));
	                item.setDrawing_no(rs.getString("drawing_no"));
	                item.setSpecification(rs.getString("specification"));
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace(); // Replace with logger in production
	    }
	    return item;
	}

	

	//INSERT ITEM MASTER DATA
	
	public void insert(ItemMasterEntity item) {
	    try (Connection conn = dm.getConnection();
	         CallableStatement stmt = conn.prepareCall("{CALL master_item_master_save(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}")) {

	        stmt.setString(1, item.getItem_name());
	        stmt.setString(2, item.getMaterial());
	        stmt.setString(3, item.getItem_type());
	        stmt.setString(4, item.getItem_sub_type());
	        stmt.setString(5, item.getHsn_code());
	        stmt.setDouble(6, item.getGst_rate());
	        stmt.setDouble(7, item.getPurchase_cost());
	        stmt.setDouble(8, item.getSelling_price());
	        stmt.setString(9, item.getUsername());
	        stmt.setString(10, item.getLogin_branch());
	        stmt.setString(11, item.getSystem_entry_date());
	        stmt.setString(12, item.getRaw_material());
	        stmt.setInt(13, item.getSub_category_id());
	        stmt.setInt(14, item.getManufacturer_id());
	        stmt.setInt(15, item.getColour_id());
	        stmt.setInt(16, item.getUnit_id());
	        stmt.setInt(17, item.getBranch_id());
	        stmt.setInt(18, item.getCategory_id());
	        stmt.setString(19, item.getDrawing_no());
	        stmt.setString(20, item.getSpecification());
	     

	        stmt.executeUpdate();
	    } catch (SQLException e) {
	        e.printStackTrace(); // Replace with proper logging
	    }
	}

	
	
	
//	DELETE ITEM MASTER
	
	
	@Transactional
	public void delete(Long id) {
	   
	    try (Connection conn = dm.getConnection();
	         CallableStatement stmt = conn.prepareCall("{CALL master_item_master_deleteById(?)}")) {

	        stmt.setLong(1, id);
	        stmt.execute();
	       
	        }
	    catch(SQLException e)
	    {
	    	e.printStackTrace();
	    }
	    } 
	
	
	
	//UPDATE BY ID
	
	@Transactional
	public void update(int id, ItemMasterEntity item) {
	    try (Connection conn = dm.getConnection();
	         CallableStatement stmt = conn.prepareCall("{CALL master_item_master_update(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}")) {

	        stmt.setInt(1, id); // From URL

	        stmt.setInt(2, item.getBranch_id());
	        stmt.setInt(3, item.getCategory_id());
	        stmt.setInt(4, item.getColour_id());
	        stmt.setString(5, item.getDrawing_no());
	        stmt.setDouble(6, item.getGst_rate());
	        stmt.setString(7, item.getHsn_code());
	        stmt.setString(8, item.getItem_code());
	        stmt.setString(9, item.getItem_name());
	        stmt.setString(10, item.getItem_sub_type());
	        stmt.setString(11, item.getItem_type());
	        stmt.setString(12, item.getLogin_branch());
	        stmt.setInt(13, item.getManufacturer_id());
	        stmt.setString(14, item.getMaterial());
	        stmt.setDouble(15, item.getPurchase_cost());
	        stmt.setString(16, item.getRaw_material());
	        stmt.setDouble(17, item.getSelling_price());
	        stmt.setString(18, item.getSpecification());
	        stmt.setInt(19, item.getSub_category_id());
	        stmt.setString(20, item.getSystem_entry_date());
	        stmt.setInt(21, item.getUnit_id());
	        stmt.setString(22, item.getUsername());

	        stmt.execute();

	    } catch (SQLException e) {
	        e.printStackTrace(); // Replace with proper logger
	    }
	}


	

}
