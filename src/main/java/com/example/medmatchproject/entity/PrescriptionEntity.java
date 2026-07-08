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
public class PrescriptionEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "File URL is required")
    private String fileurl;
    @NotBlank(message = "Upload date is required")
    private String uploaddate;
    @NotBlank(message = "Notes are required")
    @Size(min = 5, max = 200,message = "Notes must be between 5 and 200 characters")
    private String notes;
    @NotBlank(message = "Username is required")
    @Size(min = 2, max = 20,message = "Username must be between 2 and 20 characters")
    private String user;

    public PrescriptionEntity() {
    }

    public PrescriptionEntity(String fileurl, Long id, String notes, String uploaddate, String user) {
        this.fileurl = fileurl;
        this.id = id;
        this.notes = notes;
        this.uploaddate = uploaddate;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFileurl() {
        return fileurl;
    }

    public void setFileurl(String fileurl) {
        this.fileurl = fileurl;
    }

    public String getUploaddate() {
        return uploaddate;
    }

    public void setUploaddate(String uploaddate) {
        this.uploaddate = uploaddate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }
    
}



