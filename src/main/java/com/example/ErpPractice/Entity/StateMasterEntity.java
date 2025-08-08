package com.example.ErpPractice.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class StateMasterEntity {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int state_id ;
	
	@Column(name="state_name")
	private String state_name;
	
	
	private int country_id;

	public int getState_id() {
		return state_id;
	}

	public void setState_id(int state_id) {
		this.state_id = state_id;
	}

	public String getState_name() {
		return state_name;
	}

	public void setState_name(String state_name) {
		this.state_name = state_name;
	}

	public int getCountry_id() {
		return country_id;
	}

	public void setCountry_id(int country_id) {
		this.country_id = country_id;
	}

	public StateMasterEntity(int state_id, String state_name, int country_id) {
		super();
		this.state_id = state_id;
		this.state_name = state_name;
		this.country_id = country_id;
	}

	public StateMasterEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
