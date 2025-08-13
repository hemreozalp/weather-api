package com.hemreozalp.weather_app.controller;

import com.hemreozalp.weather_app.model.WeatherResponse;
import com.hemreozalp.weather_app.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/{cityName}")
    public WeatherResponse getWeather(@PathVariable String cityName){
        return weatherService.getWeather(cityName);
    }
}
