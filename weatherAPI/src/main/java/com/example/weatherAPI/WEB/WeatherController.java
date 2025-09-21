package com.example.weatherAPI.WEB;

import com.example.weatherAPI.CityForecast;
import com.example.weatherAPI.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController( WeatherService weatherService) {
        this.weatherService = weatherService;
    }


    @GetMapping("{city}")
    public CityForecast getweatherforcast (@PathVariable("city") String city){
        return this.weatherService.getCityForecast(city);

    }

}

