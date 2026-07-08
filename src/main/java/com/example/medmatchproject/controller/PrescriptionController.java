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

import com.example.medmatchproject.entity.PrescriptionEntity;
import com.example.medmatchproject.service.PrescriptionService;

import jakarta.validation.Valid;

@RestController
//@RequestMapping("/Medmatch/auth")
public class PrescriptionController{
    @Autowired
    PrescriptionService ser6;

    @PostMapping("/postpres")
    public PrescriptionEntity saveData(@Valid @RequestBody PrescriptionEntity data){
        return ser6.saveData(data);
    }

    @GetMapping("/getpres")
    public List<PrescriptionEntity> getData(){
        return ser6.getAllData();
    }

  //  @GetMapping("/getpres/{id}")
    //public ResponseEntity<?> getUserData(@PathVariable Long id){
      //  try {
        //    PrescriptionEntity getData=ser6.getUserDetails(id);
          //  return ResponseEntity.ok(getData);
      //  } catch (Exception e) {
        //    return status(HttpStatus.NOT_FOUND).body("User not found");
        //}
   // }
    @GetMapping("/getpres/{id}")
    public PrescriptionEntity getUserData(@PathVariable Long id){
        return ser6.getDataById(id);
    }

   // @PutMapping("/putpres/{id}")
 //   public PrescriptionEntity updateData(@PathVariable Long id,@RequestBody PrescriptionEntity data){
    //    return ser6.updateDatabase(id,data);
   // }
    @PutMapping("/putpres/{id}")
    public PrescriptionEntity update(@PathVariable Long id,@RequestBody PrescriptionEntity data){
        return ser6.update(id,data);
    }

 //   @DeleteMapping("/deletepres/{id}")
   // public ResponseEntity<?> getDeleteData(@PathVariable Long id){
     //   try {
       //     PrescriptionEntity getData=ser6.getDelete(id);
         //   return ResponseEntity.status(HttpStatus.OK).body(getData);
      //  } catch (Exception e) {
        //    return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
      //  }
   // }
    @DeleteMapping("/deletepres/{id}")
    public PrescriptionEntity delete(@PathVariable Long id){
        return ser6.delete(id);
    }

  //  @PatchMapping("/patchpres/{id}")
    //public ResponseEntity<?> pathMedicine(@PathVariable Long id,@RequestBody PrescriptionEntity data){
      //  try {
        //    PrescriptionEntity updateduser=ser6.patchMedicine(id,data);
          //  return ResponseEntity.ok(updateduser);
       // } catch (Exception e) {
         //   return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        //}
 //   }
    @PatchMapping("/patchpres/{id}")
   public PrescriptionEntity patchUserdata(@PathVariable Long id,@RequestBody PrescriptionEntity data){
    return ser6.patchUser(id,data);
   }
}