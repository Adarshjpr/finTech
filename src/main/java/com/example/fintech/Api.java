package com.example.fintech;

import org.springframework.web.bind.annotation.RestController;

import com.example.fintech.Repo.TxRepo;
import com.example.fintech.Repo.userRepo;
import com.example.fintech.Repo.walletRepo;
import com.example.fintech.dto.transitionDto;
import com.example.fintech.dto.userDto;
import com.example.fintech.dto.wallerDto;
import com.example.fintech.entity.Transition;
import com.example.fintech.entity.User;
import com.example.fintech.entity.Wallet;

import java.security.PrivateKey;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
public class Api {

@Autowired
    private  userRepo uRepo;

    @Autowired
    private walletRepo wRepo;


    @Autowired
    private TxRepo txRepo;

 @PostMapping("/create_user")
 public  User postMethodName(@RequestBody userDto uDto ) {
   

    User user = User.builder()
    .email(uDto.getEmail())
    .name(uDto.getName()).password(uDto.getPassword()).build();
     uRepo.save(user);


     return uRepo.save(user);
 }
 


@GetMapping("/user/{id}")
public Optional<User>  getMethodName( @PathVariable Long id) {
    return uRepo.findById(id);
}



 @PostMapping("/create_Wallet/{id}")
 public User postMethodName(@RequestBody wallerDto wDto  , @PathVariable Long id ) {
        
       Optional<User> optionalUser =    uRepo.findById(id);

       if (optionalUser.isPresent()) {
          
     User user=  optionalUser.get();

 Wallet W =  Wallet.builder().walletName(wDto.getWalletName())
 .Balance(wDto.getBalance()).user(user).build();

   user.setWallet(W);  //   user  add wallet  cascade type.id   => wallet
return  uRepo.save(user); 

/* wallet ko wallet enttiy  me set karo   save 
 */


  

       }
     else{
     return  null; 
     }

 }
 

 

 @PostMapping("/transtion/{walletId}")
 public Transition postTranstion(@RequestBody transitionDto  txDto  , @PathVariable Long walletId ) {
        
       Optional<Wallet> optionalWallet =    wRepo.findById(walletId);

       if (optionalWallet.isPresent()) {
          
     Wallet wallet=  optionalWallet.get();

Transition tx  = Transition.builder().type(txDto.getType()).amount(txDto.getAmount()).build();

tx.setWalletid(wallet);



//   user  add wallet  cascade type.id   => wallet
return  txRepo.save(tx); 

/* wallet ko wallet enttiy  me set karo   save 
 */


  

       }
     else{
     return  null; 
     }

 }


}
