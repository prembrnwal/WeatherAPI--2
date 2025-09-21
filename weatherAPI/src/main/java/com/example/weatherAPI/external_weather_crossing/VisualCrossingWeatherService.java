package com.example.weatherAPI.external_weather_crossing;

import com.example.weatherAPI.CityForecast;
import com.example.weatherAPI.WeatherService;
import com.example.weatherAPI.Exception.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service("external")
public class VisualCrossingWeatherService implements WeatherService {

    private static final Logger LOGGER = LoggerFactory.getLogger(VisualCrossingWeatherService.class);


    private static final String URL_TEMPLATE="https://weather.visualcrossing.com/VisualCrossingWebServices/rest/services/timeline/{CITY_NAME}?unitGroup=us&key={API_KEY}&contentType=json";
    @Value("${visual-crossing.api-key}")
    private String apiKey;

    private final RestClient restClient;

    public VisualCrossingWeatherService(RestClient.Builder builder) {
        this.restClient = builder.build();
    }


    @Override
    public CityForecast getCityForecast(String city) {
        String url=buildUrl(city);
        LOGGER.info("Fetching weather forecast for {}",city);

        var response=this.restClient.get()
                .uri(url)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                    throw new BadRequestException("Invalid City Name - "+ city);
                })
                .body(CityWeatherForecastResponse.class);
        return response.toCityForecast();


    }


    private String buildUrl (String city){
        return URL_TEMPLATE.replace("{CITY_NAME}",city)
                .replace("{API_KEY}",apiKey);
    }
}
