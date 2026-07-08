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

import com.example.medmatchproject.entity.PharmacyEntity;
import com.example.medmatchproject.service.PharmacyService;

import jakarta.validation.Valid;

@RestController
//@RequestMapping("/Medmatch/auth")
public class PharmacyController {

    @Autowired
    PharmacyService ser3;

    @PostMapping("/postphar")
    public PharmacyEntity saveData(@Valid @RequestBody PharmacyEntity data) {
        return ser3.saveData(data);
    }

    @GetMapping("/getphar")
    public List<PharmacyEntity> getData() {
        return ser3.getAllData();
    }

  //  @GetMapping("/getpharmacy/{id}")
    //public ResponseEntity<?> getPharmacyData(@PathVariable Long id) {
      //  try {
        //    PharmacyEntity getData = ser3.getPharmacyDetails(id);
          //  return ResponseEntity.ok(getData);
       // } catch (Exception e) {
         //   return status(HttpStatus.NOT_FOUND).body("Pharmacy not found");
       // }
   // }
    @GetMapping("/getphar/{id}")
    public PharmacyEntity getUserData(@PathVariable Long id){
        return ser3.getDataById(id);
    }

 //   @PutMapping("/putpharmacy/{id}")
  //  public PharmacyEntity updateData(@PathVariable Long id,@RequestBody PharmacyEntity data) {
    //    return ser3.updateDatabase(id, data);
   // }
    @PutMapping("/putphar/{id}")
    public PharmacyEntity update(@PathVariable Long id,@RequestBody PharmacyEntity data){
        return ser3.update(id,data);
    }

   // @DeleteMapping("/deletephar/{id}")
   // public ResponseEntity<?> getDeleteData(@PathVariable Long id) {
   //     try {
    //        PharmacyEntity getData = ser3.getDelete(id);
    //        return ResponseEntity.status(HttpStatus.OK).body(getData);
    //    } catch (Exception e) {
    //        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Pharmacy not found");
    //    }
    //}
     @DeleteMapping("/deletephar/{id}")
    public PharmacyEntity delete(@PathVariable Long id){
        return ser3.delete(id);
    }

 //   @PatchMapping("/patchpharmacy/{id}")
   // public ResponseEntity<?> patchPharmacy(@PathVariable Long id,@RequestBody PharmacyEntity data) {
     //   try {
       //     PharmacyEntity updatedPharmacy = ser3.patchPharmacy(id, data);
         //   return ResponseEntity.ok(updatedPharmacy);
      //  } catch (Exception e) {
        //    return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Pharmacy not found");
       // }
   // }
    @PatchMapping("/patchphar/{id}")
   public PharmacyEntity patchUserdata(@PathVariable Long id,@RequestBody PharmacyEntity data){
    return ser3.patchUser(id,data);
   }
}