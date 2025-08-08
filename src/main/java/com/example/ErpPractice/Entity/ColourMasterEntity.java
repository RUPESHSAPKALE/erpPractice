package com.example.ErpPractice.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ColourMasterEntity {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int colour_id;
	
	@Column(name = "colour_name")
	private String colour_name;
	
	 @Column(name = "is_active")
   	private boolean is_active;
	
	
	 public int getColour_id() {
		return colour_id;
	}

	public void setColour_id(int colour_id) {
		this.colour_id = colour_id;
	}

	public String getColour_name() {
		return colour_name;
	}

	public void setColour_name(String colour_name) {
		this.colour_name = colour_name;
	}

	public boolean isIs_active() {
		return is_active;
	}

	public void setIs_active(boolean is_active) {
		this.is_active = is_active;
	}

	public ColourMasterEntity(int colour_id, String colour_name, boolean is_active) {
		super();
		this.colour_id = colour_id;
		this.colour_name = colour_name;
		this.is_active = is_active;
	}

	public ColourMasterEntity() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
	

}
