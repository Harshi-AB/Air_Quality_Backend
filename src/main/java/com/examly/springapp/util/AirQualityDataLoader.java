package com.examly.springapp.util;

import com.examly.springapp.model.AirQuality;
import com.examly.springapp.repository.AirQualityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;

@Component
public class AirQualityDataLoader implements CommandLineRunner {

    @Autowired
    private AirQualityRepository airQualityRepository;

    @Override
    public void run(String... args) throws Exception {
       
        if (airQualityRepository.count() == 0) {
            LocalDateTime baseTime = LocalDateTime.now(ZoneId.of("Asia/Kolkata")).minusHours(24);

            airQualityRepository.save(new AirQuality("New York", 55.0, baseTime.plusHours(1)));
            airQualityRepository.save(new AirQuality("Los Angeles", 78.0, baseTime.plusHours(3)));
            airQualityRepository.save(new AirQuality("Chicago", 120.0, baseTime.plusHours(5)));
            airQualityRepository.save(new AirQuality("Houston", 95.0, baseTime.plusHours(2)));
            airQualityRepository.save(new AirQuality("San Francisco", 40.0, baseTime.plusHours(4)));

            System.out.println("Air Quality sample data loaded successfully.");
        } else {
            System.out.println(" Sample data already present, skipping data load.");
        }
    }
}
