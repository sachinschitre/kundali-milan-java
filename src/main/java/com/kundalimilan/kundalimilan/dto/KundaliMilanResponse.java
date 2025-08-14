package com.kundalimilan.kundalimilan.dto;

/**
 * Response DTO for Kundali Milan matching results
 */
public class KundaliMilanResponse {
    
    private String result;
    private String error;
    private String hint;
    
    // Default constructor
    public KundaliMilanResponse() {}
    
    // Constructor for successful response
    public KundaliMilanResponse(String result) {
        this.result = result;
    }
    
    // Constructor for error response
    public KundaliMilanResponse(String error, String hint) {
        this.error = error;
        this.hint = hint;
    }
    
    // Getters and Setters
    public String getResult() {
        return result;
    }
    
    public void setResult(String result) {
        this.result = result;
    }
    
    public String getError() {
        return error;
    }
    
    public void setError(String error) {
        this.error = error;
    }
    
    public String getHint() {
        return hint;
    }
    
    public void setHint(String hint) {
        this.hint = hint;
    }
    
    @Override
    public String toString() {
        return "KundaliMilanResponse{" +
                "result='" + result + '\'' +
                ", error='" + error + '\'' +
                ", hint='" + hint + '\'' +
                '}';
    }
}

