package com.example.ErpPractice.Entity;

import jakarta.persistence.*;

@Entity
public class CustomerTypeMasterEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_type_id")
    private Integer customerTypeId;

    @Column(name = "customer_type", length = 100)
    private String customerType;

    @Column(name = "is_active")
    private Boolean isActive;

    // Getters and Setters
    public Integer getCustomerTypeId() {
        return customerTypeId;
    }

    public void setCustomerTypeId(Integer customerTypeId) {
        this.customerTypeId = customerTypeId;
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

	public CustomerTypeMasterEntity(Integer customerTypeId, String customerType, Boolean isActive) {
		super();
		this.customerTypeId = customerTypeId;
		this.customerType = customerType;
		this.isActive = isActive;
	}

	public CustomerTypeMasterEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}
