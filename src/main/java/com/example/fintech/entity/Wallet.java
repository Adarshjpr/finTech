package com.example.fintech.entity;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;

import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Wallet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long WalletId;
@Column(name = "wallet_name" )
    private String walletName;

    private double Balance  ;  


    @OneToOne
    @JoinColumn(name = "user_fk")
   @JsonBackReference
    private  User  user;  //


@OneToMany(cascade = CascadeType.ALL  , mappedBy = "walletid")
@JsonManagedReference
private List<Transition> transition;


}
