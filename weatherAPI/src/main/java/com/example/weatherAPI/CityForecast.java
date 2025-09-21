package com.example.weatherAPI;

import java.io.Serializable;
import java.util.Collection;

public record CityForecast(
        CityInfo cityInfo,
        Collection<DayForecast> days
) implements Serializable {
}
