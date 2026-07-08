package com.example.medmatchproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.medmatchproject.entity.InteractionEntity;

@Repository
public interface InteractionRepo extends JpaRepository<InteractionEntity, Long>{

}