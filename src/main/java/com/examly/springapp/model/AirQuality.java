package com.examly.springapp.model; 
import jakarta.persistence.Entity; 
import jakarta.persistence.GeneratedValue; 
import jakarta.persistence.GenerationType; 
import jakarta.persistence.Id; 
import jakarta.validation.constraints.NotBlank; 
import jakarta.validation.constraints.NotNull; 
import java.time.LocalDateTime; 
@Entity 
public class AirQuality { 
@Id 
@GeneratedValue(strategy = GenerationType.IDENTITY) 
private Long id; 
@NotBlank(message = "City name must not be blank") 
private String city; 
@NotNull(message = "AQI value must not be null") 
private Double aqi; 
@NotNull(message = "Last updated timestamp must not be null") 
private LocalDateTime lastUpdated; 
 
    // Default Constructor 
    public AirQuality() { 
        this.lastUpdated = LocalDateTime.now(); 
    } 
 
    // Parameterized Constructor 
    public AirQuality(String city, Double aqi, LocalDateTime 
lastUpdated) { 
        this.city = city; 
        this.aqi = aqi; 
        this.lastUpdated = lastUpdated; 
    } 
 
    // Getters and Setters 
 
    public Long getId() { 
        return id; 
    } 
 
    public void setId(Long id) { 
        this.id = id; 
    } 
 
    public String getCity() { 
        return city; 
    } 
 
    public void setCity(String city) { 
        this.city = city; 
    } 
 
    public Double getAqi() { 
        return aqi; 
    } 
 
    public void setAqi(Double aqi) { 
        this.aqi = aqi; 
    } 
 
    public LocalDateTime getLastUpdated() { 
        return lastUpdated; 
    } 
 
    public void setLastUpdated(LocalDateTime lastUpdated) { 
        this.lastUpdated = lastUpdated; 
    } 
}