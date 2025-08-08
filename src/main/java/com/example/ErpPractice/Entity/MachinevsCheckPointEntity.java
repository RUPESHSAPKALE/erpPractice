package com.example.ErpPractice.Entity;

import org.springframework.data.annotation.Transient;

import jakarta.persistence.*;

@Entity
@Table(name = "machine_vs_check_point")
public class MachinevsCheckPointEntity {

	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cid")
    private int cid;

    @Column(name = "machine_id", nullable = false)
    private int machine_id;

    @Column(name = "location")
    private String location;

    @Column(name = "parameter")
    private String parameter;

    @Column(name = "plan_type_id", nullable = false)
    private int plan_type_id;

    @Column(name = "schedule_id", nullable = false)
    private int schedule_id;

    @Column(name = "entry_date")
    private String entry_date;

    @Column(name = "cmp_name")
    private String cmp_name;

    @Column(name = "ip_address")
    private String ip_address;

    @Column(name = "financial_year")
    private String financial_year;

    @Column(name = "user_name")
    private String user_name;

    @Column(name = "password")
    private String password;

    @Column(name = "check_point_id")
    private Integer check_point_id; // Nullable

    @Column(name = "serial_number")
    private String serial_number;
    
    
    @Transient
    @Column(name = "schedule_name")
    private String schedule_name;
   
    @Transient
    @Column(name = "plan_type")
    private String plan_type;
    
    
    @Transient
    @Column(name = "check_point_name")
    private String check_point_name;
    
    
    @Transient
    @Column(name = "machine_name")
    private String machine_name;



	@Transient
    @Column(name = "machine_no")
     private String machine_no;
	

    // Add getters and setters
	
    public String getMachine_name() {
		return machine_name;
	}

	public void setMachine_name(String machine_name) {
		this.machine_name = machine_name;
	}

	public String getMachine_no() {
		return machine_no;
	}

	public void setMachine_no(String machine_no) {
		this.machine_no = machine_no;
	}

   
    
    public String getSchedule_name() {
		return schedule_name;
	}

	public void setSchedule_name(String schedule_name) {
		this.schedule_name = schedule_name;
	}

	public String getPlan_type() {
		return plan_type;
	}

	public void setPlan_type(String plan_type) {
		this.plan_type = plan_type;
	}

	public String getCheck_point_name() {
		return check_point_name;
	}

	public void setCheck_point_name(String check_point_name) {
		this.check_point_name = check_point_name;
	}

	
    
   
    

    // Getters and Setters below

    public int getCid() {
        return cid;
    }

    public void setCid(int cid) {
        this.cid = cid;
    }

    public int getMachine_id() {
        return machine_id;
    }

    public void setMachine_id(int machine_id) {
        this.machine_id = machine_id;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getParameter() {
        return parameter;
    }

    public void setParameter(String parameter) {
        this.parameter = parameter;
    }

    public int getPlan_type_id() {
        return plan_type_id;
    }

    public void setPlan_type_id(int plan_type_id) {
        this.plan_type_id = plan_type_id;
    }

    public int getSchedule_id() {
        return schedule_id;
    }

    public void setSchedule_id(int schedule_id) {
        this.schedule_id = schedule_id;
    }

    public String getEntry_date() {
        return entry_date;
    }

    public void setEntry_date(String entry_date) {
        this.entry_date = entry_date;
    }

    public String getCmp_name() {
        return cmp_name;
    }

    public void setCmp_name(String cmp_name) {
        this.cmp_name = cmp_name;
    }

    public String getIp_address() {
        return ip_address;
    }

    public void setIp_address(String ip_address) {
        this.ip_address = ip_address;
    }

    public String getFinancial_year() {
        return financial_year;
    }

    public void setFinancial_year(String financial_year) {
        this.financial_year = financial_year;
    }

    public String getUser_name() {
        return user_name;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getCheck_point_id() {
        return check_point_id;
    }

    public void setCheck_point_id(Integer check_point_id) {
        this.check_point_id = check_point_id;
    }

    public String getSerial_number() {
        return serial_number;
    }

    public void setSerial_number(String serial_number) {
        this.serial_number = serial_number;
    }
    
    
    
   
    public MachinevsCheckPointEntity(
            int cid,
            int machine_id,
            String location,
            String parameter,
            int plan_type_id,
            int schedule_id,
            String entry_date,
            String cmp_name,
            String ip_address,
            String financial_year,
            String user_name,
            String password,
            Integer check_point_id,
            String plan_type,
            String check_point_name,
           
            String machine_name,
            String machine_no,
            String schedule_name,
            String serial_number
    ) {
        this.cid = cid;
        this.machine_id = machine_id;
        this.location = location;
        this.parameter = parameter;
        this.plan_type_id = plan_type_id;
        this.schedule_id = schedule_id;
        this.entry_date = entry_date;
        this.cmp_name = cmp_name;
        this.ip_address = ip_address;
        this.financial_year = financial_year;
        this.user_name = user_name;
        this.password = password;
        this.check_point_id = check_point_id;
        this.plan_type = plan_type;
        this.check_point_name = check_point_name;
        
        this.schedule_name = schedule_name;
        this.serial_number = serial_number;

        // Add these if you created fields for them
        this.machine_name = machine_name;
        this.machine_no = machine_no;
    }


	public MachinevsCheckPointEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}
