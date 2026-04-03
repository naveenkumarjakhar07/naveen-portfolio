package model;

import java.io.Serializable;

public class Item implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String brand;
    private String color;
    private String location;
    private String status; // "LOST" or "FOUND"
    private String dateReported;
    private int id;
    private static int idCounter = 1;
    
    public Item(String brand, String color, String location, String status) {
        this.brand = brand;
        this.color = color;
        this.location = location;
        this.status = status;
        this.dateReported = java.time.LocalDate.now().toString();
        this.id = idCounter++;
    }
    
    // Getters
    public int getId() { return id; }
    public String getBrand() { return brand; }
    public String getColor() { return color; }
    public String getLocation() { return location; }
    public String getStatus() { return status; }
    public String getDateReported() { return dateReported; }
    
    // Setters
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return String.format("[ID: %d] %s %s - Lost at: %s (%s) - %s", 
            id, brand, color, location, dateReported, status);
    }
}