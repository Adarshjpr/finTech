package com.example.fintech.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Transition {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long ID;

private String  type;

private Double amount;


@ManyToOne
@JoinColumn(name = "wallet_id")
   @JsonBackReference
private Wallet walletid ;

}
