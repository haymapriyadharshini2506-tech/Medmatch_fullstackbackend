package com.example.medmatchproject.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class FavoriteEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message="Username is required")
    @Size(min=2,max=20,message="User name must have only 2-20 characters ")
    private String user;
    @Size(min=2,max=20,message="Medicine name must have 2 to 50 characters")
    @NotBlank(message="must enter a medicine")
    private String medicine;
    

    public FavoriteEntity() {
    }

    public FavoriteEntity(Long id, String medicine, String user) {
        this.id = id;
        this.medicine = medicine;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getMedicine() {
        return medicine;
    }

    public void setMedicine(String medicine) {
        this.medicine = medicine;
    }
}