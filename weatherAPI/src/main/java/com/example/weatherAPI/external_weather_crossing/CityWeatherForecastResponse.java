package com.example.weatherAPI.external_weather_crossing;

import com.example.weatherAPI.CityForecast;
import com.example.weatherAPI.CityInfo;

import java.util.Collection;

public record CityWeatherForecastResponse(
        double latitude,
        double longitude,
        String resolvedAddress,
        Collection<DayForecastResponce> days
) {
    public CityForecast toCityForecast(){
        return new CityForecast(
                new CityInfo(latitude,longitude,resolvedAddress),
                days.stream().map(DayForecastResponce::toDayForecast)
                        .toList()
        );
    }
}
