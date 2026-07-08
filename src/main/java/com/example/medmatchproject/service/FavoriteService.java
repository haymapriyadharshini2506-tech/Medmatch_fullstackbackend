package com.example.medmatchproject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.medmatchproject.entity.FavoriteEntity;
import com.example.medmatchproject.exception.ResourceNotFoundException;
import com.example.medmatchproject.repository.FavoriteRepo;


@Service
public class FavoriteService{
   
    @Autowired
    FavoriteRepo rep4;
    
    public FavoriteEntity saveData(FavoriteEntity data){
        return rep4.save(data);
    }

    public List<FavoriteEntity> getAllData(){
        return rep4.findAll();
    }
   // public FavoriteEntity getUserDetails(Long id){
     //   return rep4.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));
    //}
    public FavoriteEntity getDataById(Long id){
        return rep4.findById(id).orElseThrow(()->new ResourceNotFoundException("Favorite not found"));
    }
    public FavoriteEntity update(Long id,FavoriteEntity data){
        FavoriteEntity viewData=rep4.findById(id).orElseThrow(()->new ResourceNotFoundException("Favorite not found"));
        viewData.setUser(data.getUser());
        viewData.setMedicine(data.getMedicine());
        return rep4.save(viewData);
    }
   // public FavoriteEntity getDelete(Long id){
    //    FavoriteEntity ent=rep4.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));  
   //     rep4.delete(ent);
    //    return ent;
   // }
   public FavoriteEntity delete(Long id){
        FavoriteEntity ent=rep4.findById(id).orElseThrow(()->new ResourceNotFoundException("Favorite not found"));  
        rep4.delete(ent);
        return ent;
    }

    public FavoriteEntity patchUser(Long id, FavoriteEntity data) {
    FavoriteEntity user = rep4.findById(id).orElseThrow(()->new ResourceNotFoundException("Favorite not found"));

    if(data.getUser() != null)
        user.setUser(data.getUser());

    if(data.getMedicine() != null)
        user.setMedicine(data.getMedicine());

    return rep4.save(user);
}
} 







