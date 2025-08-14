package com.kundalimilan.kundalimilan.dto;

import com.kundalimilan.kundalimilan.model.Person;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

/**
 * Request DTO for Kundali Milan matching
 */
public class KundaliMilanRequest {
    
    @NotNull(message = "Groom details are required")
    @Valid
    private Person groom;
    
    @NotNull(message = "Bride details are required")
    @Valid
    private Person bride;
    
    // Default constructor
    public KundaliMilanRequest() {}
    
    // Constructor with all fields
    public KundaliMilanRequest(Person groom, Person bride) {
        this.groom = groom;
        this.bride = bride;
    }
    
    // Getters and Setters
    public Person getGroom() {
        return groom;
    }
    
    public void setGroom(Person groom) {
        this.groom = groom;
    }
    
    public Person getBride() {
        return bride;
    }
    
    public void setBride(Person bride) {
        this.bride = bride;
    }
    
    @Override
    public String toString() {
        return "KundaliMilanRequest{" +
                "groom=" + groom +
                ", bride=" + bride +
                '}';
    }
}

