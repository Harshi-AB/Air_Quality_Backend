package com.examly.springapp.service;

import com.examly.springapp.model.AirQuality;
import java.util.List;

public interface AirQualityService {
    AirQuality saveCity(AirQuality city);
    List<AirQuality> getAllCities();
    List<AirQuality> getCitiesByName(String cityName);
    List<AirQuality> getCitiesSortedByDate();
    void deleteCity(Long id);
}