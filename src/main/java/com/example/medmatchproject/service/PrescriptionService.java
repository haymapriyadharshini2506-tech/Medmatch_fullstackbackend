package com.example.medmatchproject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.medmatchproject.entity.PrescriptionEntity;
import com.example.medmatchproject.exception.ResourceNotFoundException;
import com.example.medmatchproject.repository.PrescriptionRepo;

@Service
public class PrescriptionService{
    @Autowired
    PrescriptionRepo rep6;
    public PrescriptionEntity saveData(PrescriptionEntity data){
        return rep6.save(data);
    }
    public List<PrescriptionEntity> getAllData(){
        return rep6.findAll();
    }
  //  public PrescriptionEntity getUserDetails(Long id){
    //    return rep6.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));
    //}
    public PrescriptionEntity getDataById(Long id){
        return rep6.findById(id).orElseThrow(()->new ResourceNotFoundException("Prescription not found"));
    }
 //   public PrescriptionEntity updateDatabase(Long id,PrescriptionEntity data){
   //     PrescriptionEntity viewData=rep6.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));
     //   viewData.setId(data.getId());
       // viewData.setFileurl(data.getFileurl());
  //      viewData.setUploaddate(data.getUploaddate());
    //    viewData.setNotes(data.getNotes());
      //  viewData.setUser(data.getUser());
  //      return rep6.save(viewData);
    //}
      public PrescriptionEntity update(Long id,PrescriptionEntity data){
        PrescriptionEntity viewData=rep6.findById(id).orElseThrow(()->new ResourceNotFoundException("Prescription not found not found"));
        viewData.setFileurl(data.getFileurl());
        viewData.setUploaddate(data.getUploaddate());
        viewData.setNotes(data.getNotes());
        viewData.setUser(data.getUser());
        return rep6.save(viewData);
    }
 //   public PrescriptionEntity getDelete(Long id){
   //     PrescriptionEntity ent=rep6.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));  
     //   rep6.delete(ent);
       // return ent;
   // }
    public PrescriptionEntity delete(Long id){
        PrescriptionEntity ent=rep6.findById(id).orElseThrow(()->new ResourceNotFoundException("Prescription not found"));  
        rep6.delete(ent);
        return ent;
    }
    public PrescriptionEntity patchUser(Long id,PrescriptionEntity data) {

    PrescriptionEntity user = rep6.findById(id).orElseThrow(()->new ResourceNotFoundException("Prescription not found"));

    if(data.getFileurl() != null)
        user.setFileurl(data.getFileurl());

    if(data.getUploaddate() != null)
        user.setUploaddate(data.getUploaddate());

    if(data.getNotes() != null)
    
        user.setNotes(data.getNotes());

    if(data.getUser() != null)
        user.setUser(data.getUser());
    return rep6.save(user);
}
}