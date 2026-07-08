package com.example.medmatchproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.medmatchproject.entity.UserEntity;

@Repository
public interface UserRepo extends JpaRepository<UserEntity,Long>{

}