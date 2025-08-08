package com.example.ErpPractice.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ErpPractice.Entity.CategoryMasterEntity;

@Repository
public interface NativeQueryCategoryMasterRepo extends JpaRepository<CategoryMasterEntity , Integer> {

}
