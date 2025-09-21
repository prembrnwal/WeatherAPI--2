package com.example.weatherAPI;

import java.io.Serializable;

public record CityInfo(
        double latitude,
        double longitude,
        String address
) implements Serializable {
}
