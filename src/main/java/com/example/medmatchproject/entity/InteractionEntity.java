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
public class InteractionEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message="must enter medicine")
    @Size(min=2,max=50,message="Medicine one must be between 2 and 50 characters")
    private String medicineone;
    @NotBlank(message="Medicine two is required")
    @Size(min=2,max=50,message="Medicine one must be between 2 and 50 characters")
    private String medicinetwo;
    @NotBlank(message="Severity is required")
    private String severity;
    @NotBlank(message="Warning message is reqired")
    @Size(min=5,max=200,message="Warning msg must be between 5 to 200")
    private String warningmessage;

    public InteractionEntity() {
    }

    public InteractionEntity(Long id, String medicineone, String medicinetwo, String severity, String warningmessage) {
        this.id = id;
        this.medicineone = medicineone;
        this.medicinetwo = medicinetwo;
        this.severity = severity;
        this.warningmessage = warningmessage;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMedicineone() {
        return medicineone;
    }

    public void setMedicineone(String medicineone) {
        this.medicineone = medicineone;
    }

    public String getMedicinetwo() {
        return medicinetwo;
    }

    public void setMedicinetwo(String medicinetwo) {
        this.medicinetwo = medicinetwo;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getWarningmessage() {
        return warningmessage;
    }

    public void setWarningmessage(String warningmessage) {
        this.warningmessage = warningmessage;
    }

}



