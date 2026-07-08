package com.example.medmatchproject.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class MedicineEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Medicine name is required")
    @Size(min = 2, max = 20,message = "Medicine name must be between 2 and 20 characters")
    private String name;
    @NotBlank(message = "Generic name is required")
    @Size(min = 2, max = 30,message = "Generic name must be between 2 and 30 characters")
    private String genericname;
    @NotBlank(message = "Manufacturer is required")
    private String manufacturer;
    @NotBlank(message = "Dosage form is required")
    private String dosageform;
    @NotBlank(message = "Strength is required")
    private String strength;
    @NotBlank(message = "Description is required")
    @Size(min = 5, max = 200,message = "Description must be between 5 and 200 characters")
    private String description;
    @NotBlank(message = "Category is required")
    private String category;
    private boolean inStock;

    public MedicineEntity() {
    }

    public MedicineEntity(String category, String description, String dosageform, String genericname, Long id, boolean inStock, String manufacturer, String name, String strength) {
        this.category = category;
        this.description = description;
        this.dosageform = dosageform;
        this.genericname = genericname;
        this.id = id;
        this.inStock = inStock;
        this.manufacturer = manufacturer;
        this.name = name;
        this.strength = strength;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGenericname() {
        return genericname;
    }

    public void setGenericname(String genericname) {
        this.genericname = genericname;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getDosageform() {
        return dosageform;
    }

    public void setDosageform(String dosageform) {
        this.dosageform = dosageform;
    }

    public String getStrength() {
        return strength;
    }

    public void setStrength(String strength) {
        this.strength = strength;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isInStock() {
        return inStock;
    }

    public void setInStock(boolean inStock) {
        this.inStock = inStock;
    }

}


