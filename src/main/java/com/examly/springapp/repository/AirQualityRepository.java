package com.examly.springapp.repository;

import com.examly.springapp.model.AirQuality;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AirQualityRepository extends JpaRepository<AirQuality, Long> {

    List<AirQuality> findByCity(String city);

    List<AirQuality> findAllByOrderByLastUpdatedDesc();
}