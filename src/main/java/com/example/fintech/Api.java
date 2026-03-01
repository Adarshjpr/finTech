package com.example.fintech;

import org.springframework.web.bind.annotation.RestController;

import com.example.fintech.Repo.TxRepo;
import com.example.fintech.Repo.userRepo;
import com.example.fintech.Repo.walletRepo;
import com.example.fintech.dto.transitionDto;
import com.example.fintech.dto.userDto;
import com.example.fintech.dto.wallerDto;
import com.example.fintech.dto.projection.UserPdto;
import com.example.fintech.entity.Transition;
import com.example.fintech.entity.User;
import com.example.fintech.entity.Wallet;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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
 

 @GetMapping("/user/name/{name}")
 public List<UserPdto> getMethodName(@PathVariable String name) {
     return uRepo.findByName(name);
 }
 


@GetMapping("/user/id/{id}")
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

tx.setWallet(wallet);



//   user  add wallet  cascade type.id   => wallet
return  txRepo.save(tx); 

/* wallet ko wallet enttiy  me set karo   save 
 */


  

       }
     else{
     return  null; 
     }

 }

@GetMapping("/wallet/{walletId}/transactions")
public List<Transition> getTransactionsByWallet(@PathVariable Long walletId) {

    if(!wRepo.existsById(walletId)){
        throw new RuntimeException("Wallet not found");
    }

    return txRepo.transtionbywalletid(walletId);
}


@GetMapping("/wallet/{walletId}/transactions/page")
public Page<Transition> getTransactionsByWalletpage(
    @PathVariable Long walletId  ,
    @RequestParam int page ,
       @RequestParam int size 

    
    ) {

    if(!wRepo.existsById(walletId)){
        throw new RuntimeException("Wallet not found");
    }

    Pageable pages = PageRequest.of(page , size);

    return txRepo.transtionbywalletidpage(walletId, pages);
}

}



/*


@GetMapping("/wallet/{walletId}/transactions")
public List<Transition> getTransactionsByWallet(@PathVariable Long walletId) {

    if(!wRepo.existsById(walletId)){
        throw new RuntimeException("Wallet not found");
    }

    return txRepo.findByWalletId(walletId);
}



@GetMapping("/wallet/{walletId}/transactions/page")
public Page<Transition> getTransactionsByWallet(@PathVariable Long walletId, @RequestParam int page,
        @RequestParam int size ) {



          Pageable pageable = PageRequest.of(page, size) ;

    return txRepo.findBypages(walletId,pageable);
}


@GetMapping("/wallet/{walletId}/transactions/page/sort")
public Page<Transition> getTransactionsByWalletsort(@PathVariable Long walletId, @RequestParam int page,
        @RequestParam int size) {

 

        //  Sort sort =   direction.equalsIgnoreCase("desc")? Sort.by(field).descending():Sort.by(field).ascending();

          Pageable pageable = PageRequest.of(page, size) ;

    return txRepo.findBypagesSort(walletId,pageable);
} 
    

@GetMapping("/user/name/{name}")
public List<userPdto> name(@PathVariable String name ) {

    return uRepo.findByName(name) ;
}

*/