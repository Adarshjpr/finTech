package com.example.fintech.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.fintech.entity.Wallet;
@Repository
public interface walletRepo extends JpaRepository<Wallet , Long> {
  
}
