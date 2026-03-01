package com.example.fintech.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.fintech.dto.projection.UserPdto;
import com.example.fintech.entity.User;
import java.util.List;


@Repository
public interface userRepo extends JpaRepository<User , Long> {


// free method     findbyid   save delete update



    // drived method 
  List<UserPdto> findByName(String name);
//  select  name  email  from  User  where name = "ADARSH"
// select  name  email  from  User  where id = 500;
/*

    "name": "Adarsh",
    "email": "adarshjha755@gmail.com",
   
*/
// 10000+    500  Adarsh 
 //name
//  ADARSH => 14749873
// ADAI =>134329487
// BABAR  =>254985739487
//  CHEETE  =>3673654378 
// 100000 =>  1000 => 500
}











// List<userPdto> findByName(String name);