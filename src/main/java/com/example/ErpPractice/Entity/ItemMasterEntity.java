package com.example.ErpPractice.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "item_master")
public class ItemMasterEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    
    @Column(name = "item_code", length = 255 )
    private String item_code;

    @Column(name = "item_name", length = 255)
    private String item_name;

    @Column(name = "material", length = 255)
    private String material;

    @Column(name = "item_type", length = 255)
    private String item_type;

    @Column(name = "item_sub_type", length = 255)
    private String item_sub_type;

    @Column(name = "hsn_code", length = 255)
    private String hsn_code;

    @Column(name = "gst_rate")
    private double gst_rate;

    @Column(name = "purchase_cost")
    private double purchase_cost;

    @Column(name = "selling_price")
    private double selling_price;

    @Column(name = "username", length = 50)
    private String username;

    @Column(name = "login_branch", length = 100)
    private String login_branch;

    @Column(name = "system_entry_date", length = 255)
    private String system_entry_date;

    @Column(name = "raw_material", length = 50)
    private String raw_material;
    
   
    @Transient
    private int sub_category_id;
    
	@Column(name = "manufacturer_name")
    private String manufacturer_name;
	
	@Column(name = "colour_name")
    private String colour_name;
	
	@Column(name = "unit_name")
    private String unit_name;
	
	@Column(name = "branch_name")
    private String branch_name;
	
	@Column(name = "category_name")
    private String category_name;


    @Column(name = "sub_category_name")
    private String sub_category_name;
    

    @Column(name = "manufacturer_id")
    private int manufacturer_id;

    
   private int colour_id;

    
    
    private int unit_id;
    
   
    
    private int branch_id;

    
    private int category_id;

    @Column(name = "drawing_no", length = 50)
    private String drawing_no;

    @Column(name = "specification", length = 500)
    private String specification;
    
    
//    Getters & Settters
    
    public String getSub_category_name() {
		return sub_category_name;
	}

	public void setSub_category_name(String sub_category_name) {
		this.sub_category_name = sub_category_name;
	}
	
	public String getManufacturer_name() {
		return manufacturer_name;
	}

	public void setManufacturer_name(String manufacturer_name) {
		this.manufacturer_name = manufacturer_name;
	}

	public String getColour_name() {
		return colour_name;
	}

	public void setColour_name(String colour_name) {
		this.colour_name = colour_name;
	}

	public String getUnit_name() {
		return unit_name;
	}

	public void setUnit_name(String unit_name) {
		this.unit_name = unit_name;
	}

	public String getBranch_name() {
		return branch_name;
	}

	public void setBranch_name(String branch_name) {
		this.branch_name = branch_name;
	}

	public String getCategory_name() {
		return category_name;
	}

	public void setCategory_name(String category_name) {
		this.category_name = category_name;
	}


	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getItem_code() {
		return item_code;
	}

	public void setItem_code(String item_code) {
		this.item_code = item_code;
	}

	public String getItem_name() {
		return item_name;
	}

	public void setItem_name(String item_name) {
		this.item_name = item_name;
	}

	public String getMaterial() {
		return material;
	}

	public void setMaterial(String material) {
		this.material = material;
	}

	public String getItem_type() {
		return item_type;
	}

	public void setItem_type(String item_type) {
		this.item_type = item_type;
	}

	public String getItem_sub_type() {
		return item_sub_type;
	}

	public void setItem_sub_type(String item_sub_type) {
		this.item_sub_type = item_sub_type;
	}

	public String getHsn_code() {
		return hsn_code;
	}

	public void setHsn_code(String hsn_code) {
		this.hsn_code = hsn_code;
	}

	public double getGst_rate() {
		return gst_rate;
	}

	public void setGst_rate(double gst_rate) {
		this.gst_rate = gst_rate;
	}

	public double getPurchase_cost() {
		return purchase_cost;
	}

	public void setPurchase_cost(double purchase_cost) {
		this.purchase_cost = purchase_cost;
	}

	public double getSelling_price() {
		return selling_price;
	}

	public void setSelling_price(double selling_price) {
		this.selling_price = selling_price;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getLogin_branch() {
		return login_branch;
	}

	public void setLogin_branch(String login_branch) {
		this.login_branch = login_branch;
	}

	public String getSystem_entry_date() {
		return system_entry_date;
	}

	public void setSystem_entry_date(String system_entry_date) {
		this.system_entry_date = system_entry_date;
	}

	public String getRaw_material() {
		return raw_material;
	}

	public void setRaw_material(String raw_material) {
		this.raw_material = raw_material;
	}

	public int getSub_category_id() {
		return sub_category_id;
	}

	public void setSub_category_id(int sub_category_id) {
		this.sub_category_id = sub_category_id;
	}

	public int getManufacturer_id() {
		return manufacturer_id;
	}

	public void setManufacturer_id(int manufacturer_id) {
		this.manufacturer_id = manufacturer_id;
	}

	public int getColour_id() {
		return colour_id;
	}

	public void setColour_id(int colour_id) {
		this.colour_id = colour_id;
	}

	public int getUnit_id() {
		return unit_id;
	}

	public void setUnit_id(int unit_id) {
		this.unit_id = unit_id;
	}

	public int getBranch_id() {
		return branch_id;
	}

	public void setBranch_id(int branch_id) {
		this.branch_id = branch_id;
	}

	public int getCategory_id() {
		return category_id;
	}

	public void setCategory_id(int category_id) {
		this.category_id = category_id;
	}

	public String getDrawing_no() {
		return drawing_no;
	}

	public void setDrawing_no(String drawing_no) {
		this.drawing_no = drawing_no;
	}

	public String getSpecification() {
		return specification;
	}

	public void setSpecification(String specification) {
		this.specification = specification;
	}
	
	
	
	
//	Constructors

	public ItemMasterEntity(int id,String colour_name , String unit_name , String branch_name , String category_name, String item_code,String sub_category_name ,  String item_name, String material, String item_type,
			String item_sub_type, String hsn_code, double gst_rate, double purchase_cost, double selling_price,
			String username, String login_branch, String system_entry_date, String raw_material, int sub_category_id,
			int manufacturer_id, int colour_id, int unit_id, int branch_id, int category_id, String drawing_no,
			String specification) {
		super();
		this.id = id;
		this.item_code = item_code;
		this.item_name = item_name;
		this.material = material;
		this.item_type = item_type;
		this.item_sub_type = item_sub_type;
		this.hsn_code = hsn_code;
		this.gst_rate = gst_rate;
		this.purchase_cost = purchase_cost;
		this.selling_price = selling_price;
		this.username = username;
		this.login_branch = login_branch;
		this.system_entry_date = system_entry_date;
		this.raw_material = raw_material;
		this.sub_category_id = sub_category_id;
		this.sub_category_name= sub_category_name;
		this.manufacturer_id = manufacturer_id;
		this.colour_id = colour_id;
		this.unit_id = unit_id;
		this.branch_id = branch_id;
		this.category_id = category_id;
		this.drawing_no = drawing_no;
		this.specification = specification;
		this.colour_name = colour_name;
		this.branch_name = branch_name;
		this.category_name = category_name;
		this.unit_name = unit_name;
	}

	
	
	public ItemMasterEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
 
	
	
    
    
    

 
}
