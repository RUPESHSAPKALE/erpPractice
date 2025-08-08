package com.example.ErpPractice.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "item_master") // or your actual table
@NamedStoredProcedureQuery(
    name = "GenerateItemCodeSP",
    procedureName = "master_item_master_generateNextItemCode",
    parameters = {
        @StoredProcedureParameter(mode = ParameterMode.OUT, name = "next_item_code", type = String.class)
    }
)
public class GenerateCodeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "item_id") // primary key column in item_master
    private Integer itemId;

    // You don't need other fields unless you plan to use this entity elsewhere
}
