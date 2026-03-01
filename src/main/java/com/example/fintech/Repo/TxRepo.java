package com.example.fintech.Repo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.fintech.entity.Transition;
import java.util.List;


public interface TxRepo extends JpaRepository<Transition , Long> {


// sql ( ROW , COLUMN )  => select * from table  where name =  ? ;
// jpql (  Entity  ,  variable )  => select alias from table_name alias  where alais.column_name = :value



//  select *  from transtion  where walletid =1
//jpql
// SELECT * FROM  Transition  WHERE walletid = 1 order by amount desc
@Query("select t  from Transition t  where t.wallet.WalletId= :walletId Order By t.amount DESC")
    List<Transition>   transtionbywalletid(@Param("walletId") Long walletid);




// page || pagination  spring boot   page     50  => size 10  page  5 


@Query("select t  from Transition t  where t.wallet.WalletId= :walletId Order By t.amount DESC")
    Page<Transition>   transtionbywalletidpage(@Param("walletId") Long walletid  , Pageable page);

}

// walletid  =>10  , === param  => walletId


// Select * from  Transition where wallet_id = ?
// OBJECT 

// // transtion t =  findbyid(id);
// @Query("SELECT t FROM Transition t WHERE t.wallet.WalletId = :walletId")
// List<Transition>  findByWalletId(@Param("walletId") Long walletid);

// @Query("SELECT t FROM Transition t WHERE t.wallet.WalletId = :walletId")
//    Page<Transition>  findBypages(@Param("walletId") Long walletid , Pageable pageable) ;


// //Select * from  Transition where wallet_id = ?  limit  5  offset 0;
// // select t from Transtion t  where t.walller.Wallet =:WalletId  limi 

// //orderby 

// //Select * from  Transition where wallet_id = ? order by amount desc limit  5  offset 0;
// @Query("SELECT t FROM Transition t WHERE t.wallet.WalletId = :walletId      ORDER BY t.amount DESC")
//  Page<Transition>  findBypagesSort(@Param("walletId") Long walletid , Pageable pageable) ;