package com.example.ErpPractice.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class UnitMasterEntity {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int unit_id;
	
	@Column(name = "unit_name")
	private String unit_name;
	
	 public int getUnit_id() {
		return unit_id;
	}

	public void setUnit_id(int unit_id) {
		this.unit_id = unit_id;
	}

	public String getUnit_name() {
		return unit_name;
	}

	public void setUnit_name(String unit_name) {
		this.unit_name = unit_name;
	}

	public UnitMasterEntity(int unit_id, String unit_name) {
		super();
		this.unit_id = unit_id;
		this.unit_name = unit_name;
	}

	public UnitMasterEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

	

}
