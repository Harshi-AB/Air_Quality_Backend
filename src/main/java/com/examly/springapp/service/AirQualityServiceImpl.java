package com.examly.springapp.service;

import com.examly.springapp.exception.AirQualityNotFoundException;
import com.examly.springapp.model.AirQuality;
import com.examly.springapp.repository.AirQualityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AirQualityServiceImpl implements AirQualityService {

    @Autowired
    private AirQualityRepository airQualityRepository;

    @Override
    public AirQuality saveCity(AirQuality city) {
        return airQualityRepository.save(city);
    }

    @Override
    public List<AirQuality> getAllCities() {
        return airQualityRepository.findAll();
    }

    @Override
    public List<AirQuality> getCitiesByName(String cityName) {
        return airQualityRepository.findByCity(cityName);
    }

    @Override
    public List<AirQuality> getCitiesSortedByDate() {
        return airQualityRepository.findAllByOrderByLastUpdatedDesc();
    }

    @Override
    public void deleteCity(Long id) {
        if (!airQualityRepository.existsById(id)) {
            throw new AirQualityNotFoundException("Air Quality record with ID " + id + " not found.");
        }
        airQualityRepository.deleteById(id);
    }
}