package com.example.fintech.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.fintech.entity.User;

@Repository
public interface userRepo extends JpaRepository<User , Long> {

}
