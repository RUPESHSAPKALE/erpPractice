package com.example.ErpPractice.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "category_master")
public class CategoryMasterEntity {

	 @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "category_id")
	private Integer category_id;
	
	 @Column(name = "category_name")
	private String category_name;
	
	 @Column(name = "description")
	private String description;

	public Integer getCategory_id() {
		return category_id;
	}

	public void setCategory_id(Integer category_id) {
		this.category_id = category_id;
	}

	public String getCategory_name() {
		return category_name;
	}

	public void setCategory_name(String category_name) {
		this.category_name = category_name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public CategoryMasterEntity(Integer category_id, String category_name, String description) {
		super();
		this.category_id = category_id;
		this.category_name = category_name;
		this.description = description;
	}

	public CategoryMasterEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
