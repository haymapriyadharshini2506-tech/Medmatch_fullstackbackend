package com.example.medmatchproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.medmatchproject.entity.FavoriteEntity;

@Repository
public interface FavoriteRepo extends JpaRepository<FavoriteEntity, Long>{
    
} 