package com.healthpreservad.model;

import javax.persistence.*;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "food_intake")
public class FoodIntake {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @NotBlank(message = "Tipo de refeição é obrigatório")
    @Column(name = "meal_type", nullable = false)
    private String mealType;
    
    @Min(value = 0, message = "Calorias não pode ser negativo")
    @Column(name = "calories")
    private Integer calories;
    
    @Column(name = "date")
    private LocalDateTime date;
    
    // Constructors
    public FoodIntake() {
        this.date = LocalDateTime.now();
    }
    
    public FoodIntake(User user, String mealType, Integer calories) {
        this.user = user;
        this.mealType = mealType;
        this.calories = calories;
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
    
    public String getMealType() {
        return mealType;
    }
    
    public void setMealType(String mealType) {
        this.mealType = mealType;
    }
    
    public Integer getCalories() {
        return calories;
    }
    
    public void setCalories(Integer calories) {
        this.calories = calories;
    }
    
    public LocalDateTime getDate() {
        return date;
    }
    
    public void setDate(LocalDateTime date) {
        this.date = date;
    }
    
    @Override
    public String toString() {
        return "FoodIntake{" +
                "id=" + id +
                ", mealType='" + mealType + '\'' +
                ", calories=" + calories +
                ", date=" + date +
                '}';
    }
}


