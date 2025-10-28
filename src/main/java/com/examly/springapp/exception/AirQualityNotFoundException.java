package com.examly.springapp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class AirQualityNotFoundException extends RuntimeException {

    public AirQualityNotFoundException(String message) {
        super(message);
    }
}