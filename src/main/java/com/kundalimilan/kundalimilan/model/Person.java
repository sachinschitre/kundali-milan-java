package com.kundalimilan.kundalimilan.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Model class representing a person's birth details for Kundali Milan
 */
public class Person {
    
    @NotBlank(message = "Name is required")
    private String name;
    
    @NotNull(message = "Date of birth is required")
    private LocalDate dateOfBirth;
    
    @NotNull(message = "Time of birth is required")
    private LocalTime timeOfBirth;
    
    @NotBlank(message = "Place of birth is required")
    private String placeOfBirth;
    
    // Default constructor
    public Person() {}
    
    // Constructor with all fields
    public Person(String name, LocalDate dateOfBirth, LocalTime timeOfBirth, String placeOfBirth) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.timeOfBirth = timeOfBirth;
        this.placeOfBirth = placeOfBirth;
    }
    
    // Getters and Setters
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }
    
    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
    
    public LocalTime getTimeOfBirth() {
        return timeOfBirth;
    }
    
    public void setTimeOfBirth(LocalTime timeOfBirth) {
        this.timeOfBirth = timeOfBirth;
    }
    
    public String getPlaceOfBirth() {
        return placeOfBirth;
    }
    
    public void setPlaceOfBirth(String placeOfBirth) {
        this.placeOfBirth = placeOfBirth;
    }
    
    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", timeOfBirth=" + timeOfBirth +
                ", placeOfBirth='" + placeOfBirth + '\'' +
                '}';
    }
}

