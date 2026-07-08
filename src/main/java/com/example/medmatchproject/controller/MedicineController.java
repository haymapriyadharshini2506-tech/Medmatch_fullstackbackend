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

import com.example.medmatchproject.entity.MedicineEntity;
import com.example.medmatchproject.service.MedicineService;

import jakarta.validation.Valid;

@RestController
//@RequestMapping("/Medmatch/auth")
public class MedicineController{

    @Autowired
    MedicineService ser2;

    @PostMapping("/postmed")
public MedicineEntity saveData(@Valid @RequestBody MedicineEntity data){

    System.out.println("Reached Controller");

    return ser2.saveData(data);
}

    @GetMapping("/getmed")
    public List<MedicineEntity> getData(){
        return ser2.getAllData();
    }

    @GetMapping("/getmed/{id}")
    public MedicineEntity getUserData(@PathVariable Long id){
        return ser2.getDataById(id);
    }

 //   @PutMapping("/putmedicine/{id}")
   // public MedicineEntity updateData(@PathVariable Long id,@RequestBody MedicineEntity data){
    //    return ser2.updateDatabase(id,data);
   // }
    @PutMapping("/putmed/{id}")
    public MedicineEntity update(@PathVariable Long id,@RequestBody MedicineEntity data){
        return ser2.update(id,data);
    }

  //  @DeleteMapping("/deletemed/{id}")
   // public ResponseEntity<?> getDeleteData(@PathVariable Long id){
     //   try {
       //     MedicineEntity getData=ser2.getDelete(id);
         //   return ResponseEntity.status(HttpStatus.OK).body(getData);
       // } catch (Exception e) {
        //    return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
       // }
   // }
     @DeleteMapping("/deletemed/{id}")
    public MedicineEntity delete(@PathVariable Long id){
        return ser2.delete(id);
    }

  //  @PatchMapping("/patchmedicine/{id}")
    //public ResponseEntity<?> pathMedicine(@PathVariable Long id,@RequestBody MedicineEntity data){
      //  try {
        //    MedicineEntity updateduser=ser2.patchMedicine(id,data);
          //  return ResponseEntity.ok(updateduser);
       // } catch (Exception e) {
       //     return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        //}
   // }
    @PatchMapping("/patchmed/{id}")
   public MedicineEntity patchUserdata(@PathVariable Long id,@RequestBody MedicineEntity data){
    return ser2.patchUser(id,data);
   }
}