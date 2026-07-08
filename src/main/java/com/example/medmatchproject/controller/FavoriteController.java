package com.example.medmatchproject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.medmatchproject.entity.FavoriteEntity;
import com.example.medmatchproject.service.FavoriteService;

import jakarta.validation.Valid;

@RestController
//@RequestMapping("/Medmatch/auth")
public class FavoriteController{
    
    @Autowired
    FavoriteService ser4;

    @PostMapping("/postfav")
   
    public FavoriteEntity saveData(@Valid @RequestBody FavoriteEntity data){
        return ser4.saveData(data);
    }

    @GetMapping("/getfav")
    public List<FavoriteEntity> getData(){
        return ser4.getAllData();
    }

   // @GetMapping("/getfav/{id}")
    //public ResponseEntity<?> getUserData(@PathVariable Long id){
     //   try {
       //     FavoriteEntity getData=ser4.getUserDetails(id);
         //   return ResponseEntity.ok(getData);
        //} catch (Exception e) {
          //  return status(HttpStatus.NOT_FOUND).body("User not found");
        //}
   // }
    @GetMapping("/getfav/{id}")
    public FavoriteEntity getUser(@PathVariable Long id){
        return ser4.getDataById(id);
    }

  //  @PutMapping("/putfav/{id}")
    //public FavoriteEntity updateData(@PathVariable Long id,@RequestBody FavoriteEntity data){
      //  return ser4.updateDatabase(id,data);
   // }
    @PutMapping("/putfav/{id}")
    public FavoriteEntity update(@PathVariable Long id,@RequestBody FavoriteEntity data){
        return ser4.update(id,data);
    }

  //  @DeleteMapping("/deletefav/{id}")
    //public ResponseEntity<?> getDeleteData(@PathVariable Long id){
    //    try {
     //       FavoriteEntity getData=ser4.getDelete(id);
      //      return ResponseEntity.status(HttpStatus.OK).body(getData);
       // } catch (Exception e) {
        //    return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
      //  }
  //  }
    @DeleteMapping("/deletefav/{id}")
    public FavoriteEntity delete(@PathVariable Long id){
        return ser4.delete(id);
    }

 //   @PatchMapping("/patchfav/{id}")
   // public ResponseEntity<?> pathUser(@PathVariable Long id,@RequestBody FavoriteEntity data){
     //   try {
       //     FavoriteEntity updateduser=ser4.patchUser(id,data);
     //       return ResponseEntity.ok(updateduser);
       // } catch (Exception e) {
         //   return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
       // }
   // }
   @PatchMapping("/patchfav/{id}")
   public FavoriteEntity patchUserdata(@PathVariable Long id,@RequestBody FavoriteEntity data){
    return ser4.patchUser(id,data);
   }
   
}