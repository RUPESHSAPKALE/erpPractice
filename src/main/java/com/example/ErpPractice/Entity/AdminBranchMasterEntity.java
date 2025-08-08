package com.example.ErpPractice.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "branch_master")
public class AdminBranchMasterEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "branch_id")
    private int branchId;

    @Column(name = "branch_name")
    private String branchName;

    @Column(name = "is_active")
    private boolean isActive;

    // Getters and Setters

    public int getBranchId() {
        return branchId;
    }

    public void setBranchId(int branchId) {
        this.branchId = branchId;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public boolean isIsActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

	public AdminBranchMasterEntity(int branchId, String branchName, boolean isActive) {
		super();
		this.branchId = branchId;
		this.branchName = branchName;
		this.isActive = isActive;
	}

	public AdminBranchMasterEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
	
}
