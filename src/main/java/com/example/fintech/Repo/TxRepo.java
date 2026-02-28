package com.example.fintech.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fintech.entity.Transition;

public interface TxRepo extends JpaRepository<Transition , Long> {

}
