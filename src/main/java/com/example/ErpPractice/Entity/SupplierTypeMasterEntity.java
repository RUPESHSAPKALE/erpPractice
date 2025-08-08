package com.example.ErpPractice.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class SupplierTypeMasterEntity {

	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "supp_type_id")
    private Integer suppTypeId;

    @Column(name = "supp_type", length = 50)
    private String suppType;

    // Getters and Setters

    public Integer getSuppTypeId() {
        return suppTypeId;
    }

    public void setSuppTypeId(Integer suppTypeId) {
        this.suppTypeId = suppTypeId;
    }

    public String getSuppType() {
        return suppType;
    }

    public void setSuppType(String suppType) {
        this.suppType = suppType;
    }

    // Optional: toString()

    @Override
    public String toString() {
        return "SupplierTypeMasterEntity{" +
                "suppTypeId=" + suppTypeId +
                ", suppType='" + suppType + '\'' +
                '}';
    }

	public SupplierTypeMasterEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
    
}
