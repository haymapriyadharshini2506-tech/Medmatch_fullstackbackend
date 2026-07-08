package com.example.medmatchproject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.medmatchproject.entity.UserEntity;
import com.example.medmatchproject.service.UserService;

import jakarta.validation.Valid;

@RestController
//@RequestMapping("/Medmatch/auth")
public class UserController{

    @Autowired
    UserService ser1;

    @PostMapping("/postuser")
    public UserEntity saveData(@Valid @RequestBody UserEntity data){
        return ser1.saveData(data);
    }

    @GetMapping("/getallusers")
    public List<UserEntity> getData(){
        return ser1.getAllData();
    }

 //   @GetMapping("/getuser/{id}")
   // public ResponseEntity<?> getUserData(@PathVariable Long id){
     //   try {
       //     UserEntity getData=ser1.getUserDetails(id);
         //   return ResponseEntity.ok(getData);
       // } catch (Exception e) {
         //   return status(HttpStatus.NOT_FOUND).body("User not found");
       // }
   // }
    @GetMapping("/getuser/{id}")
    public UserEntity getUserData(@PathVariable Long id){
        return ser1.getDataById(id);
    }

 //   @PutMapping("/putuser/{id}")
   // public UserEntity updateData(@PathVariable Long id,@RequestBody UserEntity data){
     //   return ser1.updateDatabase(id,data);
    //}
    @PutMapping("/updateuser/{id}")
    public UserEntity update(@PathVariable Long id,@RequestBody UserEntity data){
        return ser1.update(id,data);
    }


 //   @DeleteMapping("/deleteuser/{id}")
   // public ResponseEntity<?> getDeleteData(@PathVariable Long id){
     //   try {
       //     UserEntity getData=ser1.getDelete(id);
         //   return ResponseEntity.status(HttpStatus.OK).body(getData);
       // } catch (Exception e) {
         //   return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
       // }
   // }
    @DeleteMapping("/deleteuser/{id}")
    public UserEntity delete(@PathVariable Long id){
        return ser1.delete(id);
    }

 //   @PatchMapping("/patchuser/{id}")
   // public ResponseEntity<?> pathUser(@PathVariable Long id,@RequestBody UserEntity data){
     //   try {
       //     UserEntity updateduser=ser1.patchUser(id,data);
         //   return ResponseEntity.ok(updateduser);
        //} catch (Exception e) {
          //  return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
       // }
   // }
    @PatchMapping("/patchuser/{id}")
   public UserEntity patchUserdata(@PathVariable Long id,@RequestBody UserEntity data){
    return ser1.patchUser(id,data);
   }
  @GetMapping("/csrf")
    public CsrfToken csrf(CsrfToken token){
        return token;
    }
    @GetMapping("/hello")
    public String hello(){
      return "hello";
    }
    @PostMapping("/Medmatch/auth/token")
    public String generateTokens(@RequestParam ("mail") String gmail){
    return ser1.generateToken(gmail);
 }



}