package com.examly.springapp.controller;

import com.examly.springapp.model.AirQuality;
import com.examly.springapp.service.AirQualityService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/airquality")
@CrossOrigin(origins = {
        "http://localhost:8081",
        "http://localhost:3000"
})
public class AirQualityController {

    @Autowired
    private AirQualityService airQualityService;

  
    @PostMapping("/addCity")
    public ResponseEntity<AirQuality> addCity(@Valid @RequestBody AirQuality city) {
        AirQuality createdCity = airQualityService.saveCity(city);
        return new ResponseEntity<>(createdCity, HttpStatus.OK);
    }

 
    @GetMapping("/allCities")
    public ResponseEntity<List<AirQuality>> getAllCities() {
        List<AirQuality> cities = airQualityService.getAllCities();
        return new ResponseEntity<>(cities, HttpStatus.OK);
    }

   
    @GetMapping("/byCity")
    public ResponseEntity<List<AirQuality>> getCitiesByName(@RequestParam String cityName) {
        List<AirQuality> cities = airQualityService.getCitiesByName(cityName);
        return new ResponseEntity<>(cities, HttpStatus.OK);
    }

 
    @GetMapping("/sortedByDate")
    public ResponseEntity<List<AirQuality>> getCitiesSortedByDate() {
        List<AirQuality> cities = airQualityService.getCitiesSortedByDate();
        return new ResponseEntity<>(cities, HttpStatus.OK);
    }
  
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCity(@PathVariable Long id) {
        airQualityService.deleteCity(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
