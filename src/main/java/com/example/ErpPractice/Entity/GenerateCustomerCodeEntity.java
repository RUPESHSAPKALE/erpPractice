package com.example.ErpPractice.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedStoredProcedureQuery;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureParameter;
import jakarta.persistence.Table;


@Entity
@Table(name = "customer_master")
@NamedStoredProcedureQuery(
	    name = "GenerateCustomerCodeSP",
	    procedureName = "master_customer_master_generateNextCustCode",
	    parameters = {
	        @StoredProcedureParameter(mode = ParameterMode.OUT, name = "next_customer_code", type = String.class)
	    }
	)
public class GenerateCustomerCodeEntity {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cust_id") // primary key column in item_master
    private Integer custId;
	

}
