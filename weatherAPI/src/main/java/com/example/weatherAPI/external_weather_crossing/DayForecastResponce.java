package com.example.weatherAPI.external_weather_crossing;

import com.example.weatherAPI.DayForecast;
import com.example.weatherAPI.TemperatureInfo;
import com.fasterxml.jackson.annotation.JsonAlias;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

public record DayForecastResponce(
        @JsonAlias("datetime") String date,
        @JsonAlias("datetimeEpoch") long dateEpoch,
@JsonAlias("tempmax") double maxTemperature,
@JsonAlias("tempmin") double minTemperature,
@JsonAlias("temp") double temperature,
@JsonAlias("feelslikemax") double feelsMaxTemperature,
@JsonAlias("feelslikemin") double feelsMinTemperature,
@JsonAlias("feelslike") double feelsLikeTemperature,
        double dew,
        double humidity,
@JsonAlias("windspeed") double windSpeed,
        double pressure,
        double visibility,
        long sunriseEpoch,
        long sunsetEpoch,
        String conditions,
        String description,
        String icon

) {
    public DayForecast toDayForecast() {

        return new DayForecast(
                LocalDate.ofEpochDay(dateEpoch),
                new TemperatureInfo(maxTemperature, minTemperature, temperature),
                new TemperatureInfo(feelsMaxTemperature, feelsMinTemperature, feelsLikeTemperature),
                dew,
                humidity,
                windSpeed,
                pressure,
                visibility,
                LocalDateTime.ofEpochSecond(sunriseEpoch, 0, ZoneOffset.UTC),
                LocalDateTime.ofEpochSecond(sunsetEpoch, 0, ZoneOffset.UTC),
                conditions,
                description,
                icon

        );
    }
}
