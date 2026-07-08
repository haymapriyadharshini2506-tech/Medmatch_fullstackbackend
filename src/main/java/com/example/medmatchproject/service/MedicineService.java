package com.example.medmatchproject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.medmatchproject.entity.MedicineEntity;
import com.example.medmatchproject.exception.MedicineConflictException;
import com.example.medmatchproject.exception.MedicineNotFoundException;
import com.example.medmatchproject.repository.MedicineRepo;
@Service
public class MedicineService{
    @Autowired
    MedicineRepo rep2;
    public MedicineEntity saveData(MedicineEntity data){
        if (rep2.existsByName(data.getName())) {
        throw new MedicineConflictException("Medicine already exists");
    }

        return rep2.save(data);
    }
    public List<MedicineEntity> getAllData(){
        return rep2.findAll();
    }
    
   public MedicineEntity update(Long id, MedicineEntity data){

    MedicineEntity viewData = rep2.findById(id)
            .orElseThrow(() -> new MedicineNotFoundException("Medicine not found"));

    viewData.setName(data.getName());
    viewData.setGenericname(data.getGenericname());
    viewData.setManufacturer(data.getManufacturer());
    viewData.setDosageform(data.getDosageform());
    viewData.setStrength(data.getStrength());
    viewData.setDescription(data.getDescription());
    viewData.setCategory(data.getCategory());
    viewData.setInStock(data.isInStock());

    return rep2.save(viewData);
}
    public MedicineEntity delete(Long id){
        MedicineEntity ent=rep2.findById(id).orElseThrow(()->new MedicineNotFoundException("Medicine not found"));  
        rep2.delete(ent);
        return ent;
    }
     public MedicineEntity getDataById(Long id){
        return rep2.findById(id).orElseThrow(()->new MedicineNotFoundException("Medicine not found"));
    }
    public MedicineEntity patchUser(Long id, MedicineEntity data) {

    MedicineEntity medicine = rep2.findById(id).orElseThrow(() -> new MedicineNotFoundException("Medicine not found"));
    if(data.getName() != null)
        medicine.setName(data.getName());

    if(data.getGenericname() != null)
        medicine.setGenericname(data.getGenericname());

    if(data.getManufacturer() != null)
        medicine.setManufacturer(data.getManufacturer());

    if(data.getDosageform() != null)
        medicine.setDosageform(data.getDosageform());

    if(data.getStrength() != null)
        medicine.setStrength(data.getStrength());

    if(data.getDescription() != null)
        medicine.setDescription(data.getDescription());

    if(data.getCategory() != null)
        medicine.setCategory(data.getCategory());

    medicine.setInStock(data.isInStock());

    return rep2.save(medicine);
}

    
}

