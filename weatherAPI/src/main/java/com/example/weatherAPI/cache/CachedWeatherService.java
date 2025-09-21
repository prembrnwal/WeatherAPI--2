package com.example.weatherAPI.cache;

import com.example.weatherAPI.CityForecast;
import com.example.weatherAPI.WeatherService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@Primary
public class CachedWeatherService implements WeatherService {

    private static final Logger log = LoggerFactory.getLogger(CachedWeatherService.class);
    private final WeatherService delegate;
    private final RedisTemplate<String, CachedCityForecast> redisTemplate;

    public CachedWeatherService(@Qualifier("external") WeatherService delegate , RedisConnectionFactory redisConnectionFactory) {
        this.delegate = delegate;
        this.redisTemplate=new RedisTemplate<>();
        this.redisTemplate.setConnectionFactory(redisConnectionFactory);
        
        // Configure serializers
        this.redisTemplate.setKeySerializer(new StringRedisSerializer());
        this.redisTemplate.setValueSerializer(new GenericJackson2JsonRedisSerializer());
        this.redisTemplate.setHashKeySerializer(new StringRedisSerializer());
        this.redisTemplate.setHashValueSerializer(new GenericJackson2JsonRedisSerializer());
        
        this.redisTemplate.afterPropertiesSet();
    }

    @Override
    public CityForecast getCityForecast(String city) {
        CachedCityForecast cachedCityForecast = redisTemplate.opsForValue().get(city);
        if(cachedCityForecast == null){
            log.info("Cache miss for {}" , city);
            try{
                CityForecast cityForecast = delegate.getCityForecast(city);
                cachedCityForecast =new CachedCityForecast(cityForecast,null);
            } catch(RuntimeException e){
                cachedCityForecast= new CachedCityForecast(null,e);

            }
            log.info("Putting {} into cache",city);
            redisTemplate.opsForValue().set(city,cachedCityForecast, Duration.ofSeconds(10));

        }
        else{
            log.info("Cached hit for {}",city);
        }
        if(cachedCityForecast.exception()!=null){
            throw cachedCityForecast.exception();
        }
        return cachedCityForecast.forecast();

    }
}
