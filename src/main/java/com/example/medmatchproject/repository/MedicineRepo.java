package com.example.medmatchproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.medmatchproject.entity.MedicineEntity;

@Repository
public interface MedicineRepo extends JpaRepository<MedicineEntity, Long>{

    public Object findById(int id);
    boolean existsByName(String name);
    
}