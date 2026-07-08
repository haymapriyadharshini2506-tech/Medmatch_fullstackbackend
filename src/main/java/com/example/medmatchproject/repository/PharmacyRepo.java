package com.example.medmatchproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.medmatchproject.entity.PharmacyEntity;

@Repository
public interface PharmacyRepo extends JpaRepository<PharmacyEntity, Long> {


}