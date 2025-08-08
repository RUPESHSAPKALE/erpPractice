package com.example.ErpPractice.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ManufacturerMasterEntity {
	
	 @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "manufacturer_id")
	private int manufacturer_id ;
	
   @Column(name = "manufacturer_name")
  	private String  manufacturer_name;
	
   @Column(name = "is_active")
	private boolean is_active;

public int getManufacturer_id() {
	return manufacturer_id;
}

public void setManufacturer_id(int manufacturer_id) {
	this.manufacturer_id = manufacturer_id;
}

public String getManufacturer_name() {
	return manufacturer_name;
}

public void setManufacturer_name(String manufacturer_name) {
	this.manufacturer_name = manufacturer_name;
}

public boolean isIs_active() {
	return is_active;
}

public void setIs_active(boolean is_active) {
	this.is_active = is_active;
}

public ManufacturerMasterEntity(int manufacturer_id, String manufacturer_name, boolean is_active) {
	super();
	this.manufacturer_id = manufacturer_id;
	this.manufacturer_name = manufacturer_name;
	this.is_active = is_active;
}

public ManufacturerMasterEntity() {
	super();
	// TODO Auto-generated constructor stub
}
   
   

}
