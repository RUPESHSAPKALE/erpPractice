package com.example.ErpPractice.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "sub_category_master")
public class SubCategoryMasterEntity {
	
	 @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "sub_category_id")
	private Integer sub_category_id;
	
	 @Column(name = "sub_category_name")
	private String sub_category_name;
	
	 @Column(name = "description")
	private String description;
	
	 @Column(name = "category_id")
	private Integer category_id;

	public Integer getSub_category_id() {
		return sub_category_id;
	}

	public void setSub_category_id(Integer sub_category_id) {
		this.sub_category_id = sub_category_id;
	}

	public String getSub_category_name() {
		return sub_category_name;
	}

	public void setSub_category_name(String sub_category_name) {
		this.sub_category_name = sub_category_name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getCategory_id() {
		return category_id;
	}

	public void setCategory_id(Integer category_id) {
		this.category_id = category_id;
	}

	public SubCategoryMasterEntity(Integer sub_category_id, String sub_category_name, String description,
			Integer category_id) {
		super();
		this.sub_category_id = sub_category_id;
		this.sub_category_name = sub_category_name;
		this.description = description;
		this.category_id = category_id;
	}

	public SubCategoryMasterEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	 
	 
	 

}
