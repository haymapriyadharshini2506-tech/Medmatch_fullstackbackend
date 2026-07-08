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

import com.example.medmatchproject.entity.InteractionEntity;
import com.example.medmatchproject.service.InteractionService;

import jakarta.validation.Valid;

@RestController
//@RequestMapping("/Medmatch/auth")
public class InteractionController{
    @Autowired
    InteractionService ser5;

    @PostMapping("/postint")
    public InteractionEntity saveData(@Valid @RequestBody InteractionEntity data){
        return ser5.saveData(data);
    }

    @GetMapping("/getint")
    public List<InteractionEntity> getData(){
        return ser5.getAllData();
    }

  //  @GetMapping("/getint/{id}")
    //public ResponseEntity<?> getUserData(@PathVariable Long id){
      //  try {
        //    InteractionEntity getData= ser5.getUserDetails(id);
          //  return ResponseEntity.ok(getData);
       // } catch (Exception e) {
      //      return status(HttpStatus.NOT_FOUND).body("User not found");
       // }
   // }

   @GetMapping("/get/{id}")
    public InteractionEntity getUser(@PathVariable Long id){
        return ser5.getDataById(id);
    }

  //  @PutMapping("/putint/{id}")
    //public InteractionEntity updateData(@PathVariable Long id,@RequestBody InteractionEntity data){
   //     return ser5.updateDatabase(id,data);
   // }
    
    @PutMapping("/putint/{id}")
    public InteractionEntity update(@PathVariable Long id,@RequestBody InteractionEntity data){
        return ser5.update(id,data);
    }

 //   @DeleteMapping("/deleteint/{id}")
   // public ResponseEntity<?> getDeleteData(@PathVariable Long id){
     //   try {
       //     InteractionEntity getData=ser5.getDelete(id);
         //   return ResponseEntity.status(HttpStatus.OK).body(getData);
      //  } catch (Exception e) {
      //      return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
       // }
   // }
    @DeleteMapping("/deleteint/{id}")
    public InteractionEntity delete(@PathVariable Long id){
        return ser5.delete(id);
    }

   // @PatchMapping("/patchint/{id}")
    //public ResponseEntity<?> pathUser(@PathVariable Long id,@RequestBody InteractionEntity data){
      //  try {
        //    InteractionEntity updateduser=ser5.patchUser(id,data);
      //      return ResponseEntity.ok(updateduser);
       // } catch (Exception e) {
      //      return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
      //  }
   // }
    @PatchMapping("/patchint/{id}")
   public InteractionEntity patchUserdata(@PathVariable Long id,@RequestBody InteractionEntity data){
    return ser5.patchUser(id,data);
   }
}