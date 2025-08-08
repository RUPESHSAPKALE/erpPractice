package com.example.ErpPractice.Entity;

import jakarta.persistence.*;

@Entity
public class AdminLoginUserMasterEntity {

	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "login_user_id")
    private int loginUserId;

    @Column(name = "user_name", length = 50)
    private String userName;

    @Column(name = "password", length = 50)
    private String password;

    
    @Column(name = "roleid")
    private int roleId;

    @Column(name = "employee_id")
    private int employeeId;

    @Column(name = "branch_id")
    private int branchId;

    @Column(name = "system_entry_date", length = 255)
    private String systemEntryDate;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "is_loggedin")
    private Boolean isLoggedIn;

   

    @Column(name = "employee_name", length = 255)
    private String employeeName;



	public int getLoginUserId() {
		return loginUserId;
	}



	public void setLoginUserId(int loginUserId) {
		this.loginUserId = loginUserId;
	}



	public String getUserName() {
		return userName;
	}



	public void setUserName(String userName) {
		this.userName = userName;
	}



	public String getPassword() {
		return password;
	}



	public void setPassword(String password) {
		this.password = password;
	}



	public int getRoleId() {
		return roleId;
	}



	public void setRoleId(int roleId) {
		this.roleId = roleId;
	}



	public int getEmployeeId() {
		return employeeId;
	}



	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}



	public int getBranchId() {
		return branchId;
	}



	public void setBranchId(int branchId) {
		this.branchId = branchId;
	}



	public String getSystemEntryDate() {
		return systemEntryDate;
	}



	public void setSystemEntryDate(String systemEntryDate) {
		this.systemEntryDate = systemEntryDate;
	}



	public Boolean getIsActive() {
		return isActive;
	}



	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}



	public Boolean getIsLoggedIn() {
		return isLoggedIn;
	}



	public void setIsLoggedIn(Boolean isLoggedIn) {
		this.isLoggedIn = isLoggedIn;
	}



	public String getEmployeeName() {
		return employeeName;
	}



	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}


	public AdminLoginUserMasterEntity(int loginUserId, String userName, String password, int roleId, int employeeId,
			int branchId, String systemEntryDate, Boolean isActive, Boolean isLoggedIn, String employeeName) {
		super();
		this.loginUserId = loginUserId;
		this.userName = userName;
		this.password = password;
		this.roleId = roleId;
		this.employeeId = employeeId;
		this.branchId = branchId;
		this.systemEntryDate = systemEntryDate;
		this.isActive = isActive;
		this.isLoggedIn = isLoggedIn;
		this.employeeName = employeeName;
	}



	public AdminLoginUserMasterEntity() {
		super();
		// TODO Auto-generated constructor stub
	}

    
    
}
