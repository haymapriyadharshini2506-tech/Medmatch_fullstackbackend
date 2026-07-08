package com.example.medmatchproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.medmatchproject.entity.PrescriptionEntity;

@Repository
public interface PrescriptionRepo extends JpaRepository<PrescriptionEntity, Long>{
    
}