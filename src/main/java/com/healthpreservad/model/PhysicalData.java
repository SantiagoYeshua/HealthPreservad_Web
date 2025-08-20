package com.healthpreservad.model;

import javax.persistence.*;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "physical_data")
public class PhysicalData {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @DecimalMin(value = "0.0", inclusive = false, message = "Altura deve ser maior que zero")
    @Column(name = "height_cm", precision = 5, scale = 2)
    private BigDecimal heightCm;
    
    @DecimalMin(value = "0.0", inclusive = false, message = "Peso deve ser maior que zero")
    @Column(name = "weight_kg", precision = 5, scale = 2)
    private BigDecimal weightKg;
    
    @Column(name = "blood_pressure", length = 50)
    private String bloodPressure;
    
    @DecimalMin(value = "0.0", inclusive = false, message = "Glicemia deve ser maior que zero")
    @Column(name = "blood_glucose", precision = 5, scale = 2)
    private BigDecimal bloodGlucose;
    
    @Column(name = "date")
    private LocalDateTime date;
    
    // Constructors
    public PhysicalData() {
        this.date = LocalDateTime.now();
    }
    
    public PhysicalData(User user, BigDecimal heightCm, BigDecimal weightKg, 
                       String bloodPressure, BigDecimal bloodGlucose) {
        this.user = user;
        this.heightCm = heightCm;
        this.weightKg = weightKg;
        this.bloodPressure = bloodPressure;
        this.bloodGlucose = bloodGlucose;
        this.date = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public BigDecimal getHeightCm() {
        return heightCm;
    }
    
    public void setHeightCm(BigDecimal heightCm) {
        this.heightCm = heightCm;
    }
    
    public BigDecimal getWeightKg() {
        return weightKg;
    }
    
    public void setWeightKg(BigDecimal weightKg) {
        this.weightKg = weightKg;
    }
    
    public String getBloodPressure() {
        return bloodPressure;
    }
    
    public void setBloodPressure(String bloodPressure) {
        this.bloodPressure = bloodPressure;
    }
    
    public BigDecimal getBloodGlucose() {
        return bloodGlucose;
    }
    
    public void setBloodGlucose(BigDecimal bloodGlucose) {
        this.bloodGlucose = bloodGlucose;
    }
    
    public LocalDateTime getDate() {
        return date;
    }
    
    public void setDate(LocalDateTime date) {
        this.date = date;
    }
    
    @Override
    public String toString() {
        return "PhysicalData{" +
                "id=" + id +
                ", heightCm=" + heightCm +
                ", weightKg=" + weightKg +
                ", bloodPressure=\'" + bloodPressure + '\'' +
                ", bloodGlucose=" + bloodGlucose +
                ", date=" + date +
                "}";
    }
}


