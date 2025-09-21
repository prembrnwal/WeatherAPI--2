package com.example.weatherAPI;

import java.io.Serializable;

public record TemperatureInfo(
        double max,
        double min,
        double temp
)implements Serializable {
}
