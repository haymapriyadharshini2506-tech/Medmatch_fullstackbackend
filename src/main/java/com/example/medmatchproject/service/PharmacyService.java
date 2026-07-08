package com.example.medmatchproject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.medmatchproject.entity.PharmacyEntity;
import com.example.medmatchproject.exception.ResourceNotFoundException;
import com.example.medmatchproject.repository.PharmacyRepo;

@Service
public class PharmacyService {

    @Autowired
    PharmacyRepo rep3;

    public PharmacyEntity saveData(PharmacyEntity data) {
        return rep3.save(data);
    }

    public List<PharmacyEntity> getAllData() {
        return rep3.findAll();
    }

  //  public PharmacyEntity getPharmacyDetails(Long id) {
    //    return rep3.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pharmacy not found"));
    //}
    public PharmacyEntity getDataById(Long id){
        return rep3.findById(id).orElseThrow(()->new ResourceNotFoundException("Pharmacy not found"));
    }

    public PharmacyEntity update(Long id, PharmacyEntity data) {

        PharmacyEntity viewData = rep3.findById(id).orElseThrow(() -> new ResourceNotFoundException("Pharmacy not found"));

        viewData.setName(data.getName());
        viewData.setAddress(data.getAddress());
        viewData.setCity(data.getCity());
        viewData.setPincode(data.getPincode());
        viewData.setPhone(data.getPhone());
        viewData.setLatitude(data.getLatitude());
        viewData.setLongitude(data.getLongitude());
        viewData.setOpeningHours(data.getOpeningHours());

        return rep3.save(viewData);
    }

 //   public PharmacyEntity getDelete(Long id) {
//
  //      PharmacyEntity ent = rep3.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pharmacy not found"));
    //    rep3.delete(ent);
      //  return ent;
   // }
    
    public PharmacyEntity delete(Long id) {

        PharmacyEntity ent = rep3.findById(id).orElseThrow(() -> new ResourceNotFoundException("Pharmacy not found"));
        rep3.delete(ent);
        return ent;
    }

    public PharmacyEntity patchUser(Long id, PharmacyEntity data) {

        PharmacyEntity pharmacy = rep3.findById(id).orElseThrow(() -> new ResourceNotFoundException("Pharmacy not found"));

        if (data.getName() != null)
            pharmacy.setName(data.getName());

        if (data.getAddress() != null)
            pharmacy.setAddress(data.getAddress());

        if (data.getCity() != null)
            pharmacy.setCity(data.getCity());

        if (data.getPincode() != null)
            pharmacy.setPincode(data.getPincode());

        if (data.getPhone() != null)
            pharmacy.setPhone(data.getPhone());

        if (data.getLatitude() != null)
            pharmacy.setLatitude(data.getLatitude());

        if (data.getLongitude() != null)
            pharmacy.setLongitude(data.getLongitude());

        if (data.getOpeningHours() != null)
            pharmacy.setOpeningHours(data.getOpeningHours());

        return rep3.save(pharmacy);
    }
}