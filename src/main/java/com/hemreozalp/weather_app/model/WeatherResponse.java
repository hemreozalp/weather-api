package com.hemreozalp.weather_app.model;

import lombok.Data;

@Data
public class WeatherResponse {

    private String city;
    private String description;
    private double temperature;
    private String sunrise;
    private String sunset;

    private double lon;
    private double lat;
}
