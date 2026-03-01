package com.example.fintech.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity

@Table(indexes = {

    @Index(name = "idx_user_name" , columnList = "name")

})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

    //id , name , email , password;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private String name;

    @Column(name = "email" , unique = true )
    private String email;

    private String password;
    
    @JsonManagedReference
@OneToOne(mappedBy = "user" , cascade =  CascadeType.ALL)
    private Wallet wallet;
}
