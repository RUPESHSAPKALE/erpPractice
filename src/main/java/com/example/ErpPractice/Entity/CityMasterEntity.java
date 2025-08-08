package com.example.ErpPractice.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class CityMasterEntity {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int city_id;
	
	@Column(name="city_name")
	private String city_name;
	
	
	private int state_id;

	public int getCity_id() {
		return city_id;
	}

	public void setCity_id(int city_id) {
		this.city_id = city_id;
	}

	public String getCity_name() {
		return city_name;
	}

	public void setCity_name(String city_name) {
		this.city_name = city_name;
	}

	public int getState_id() {
		return state_id;
	}

	public void setState_id(int state_id) {
		this.state_id = state_id;
	}

	public CityMasterEntity(int city_id, String city_name, int state_id) {
		super();
		this.city_id = city_id;
		this.city_name = city_name;
		this.state_id = state_id;
	}

	public CityMasterEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
