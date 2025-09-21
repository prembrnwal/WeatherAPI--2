package com.example.weatherAPI.cache;

import com.example.weatherAPI.CityForecast;

import java.io.Serializable;

public record CachedCityForecast(
        CityForecast forecast,
        RuntimeException exception
)implements Serializable {
}
