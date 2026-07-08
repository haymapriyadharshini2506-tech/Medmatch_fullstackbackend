package com.example.medmatchproject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.medmatchproject.entity.InteractionEntity;
import com.example.medmatchproject.exception.ResourceNotFoundException;
import com.example.medmatchproject.repository.InteractionRepo;

@Service
public class InteractionService{
    @Autowired
    InteractionRepo rep5;
    public InteractionEntity saveData(InteractionEntity data){
        return rep5.save(data);
    }
    public List<InteractionEntity> getAllData(){
        return rep5.findAll();
    }
   // public InteractionEntity getUserDetails(Long id){
     //   return rep5.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));
    //}
    public InteractionEntity getDataById(Long id){
        return rep5.findById(id).orElseThrow(()->new ResourceNotFoundException("Interaction not found"));
    }
  //  public InteractionEntity updateDatabase(Long id,InteractionEntity data){
   //     InteractionEntity viewData=rep5.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));
   //     viewData.setId(data.getId());
   //     viewData.setMedicineone(data.getMedicineone());
  //      viewData.setMedicinetwo(data.getMedicinetwo());
   //     viewData.setSeverity(data.getSeverity());
   //     viewData.setWarningmessage(data.getWarningmessage());
   //     return rep5.save(viewData); 
 //   }
    public InteractionEntity update(Long id,InteractionEntity data){
        InteractionEntity viewData=rep5.findById(id).orElseThrow(()->new ResourceNotFoundException("Interaction not found"));
        viewData.setMedicineone(data.getMedicineone());
        viewData.setMedicinetwo(data.getMedicinetwo());
        viewData.setSeverity(data.getSeverity());
        viewData.setWarningmessage(data.getWarningmessage());
        return rep5.save(viewData);
    }
 //   public InteractionEntity getDelete(Long id){
 //       InteractionEntity ent=rep5.findById(id).orElseThrow(()->new UserNotFoundException("User not found"));  
 //       rep5.delete(ent);
 //       return ent;
 //   }
    public InteractionEntity delete(Long id){
        InteractionEntity ent=rep5.findById(id).orElseThrow(()->new ResourceNotFoundException("Interaction not found"));  
        rep5.delete(ent);
        return ent;
    }
    public InteractionEntity patchUser(Long id, InteractionEntity data) {

    InteractionEntity user = rep5.findById(id).orElseThrow(()->new ResourceNotFoundException("Interaction not found"));

    if(data.getMedicineone() != null)
        user.setMedicineone(data.getMedicineone());

    if(data.getMedicinetwo() != null)
        user.setMedicinetwo(data.getMedicinetwo());

    if(data.getSeverity() != null)
        user.setSeverity(data.getSeverity());

    if(data.getWarningmessage() != null)
        user.setWarningmessage(data.getWarningmessage());
    return rep5.save(user);
}
}