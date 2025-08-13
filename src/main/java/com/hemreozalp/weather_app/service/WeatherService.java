package com.hemreozalp.weather_app.service;

import com.hemreozalp.weather_app.model.WeatherResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@Service
public class WeatherService {
        @Value("${weather.api.key}")
        private String apiKey;

        @Value("${weather.api.url}")
        private String apiUrl;

        private final RestTemplate restTemplate = new RestTemplate();

        private static final DateTimeFormatter TIME_FORMATTER =
                DateTimeFormatter.ofPattern("HH:mm").withZone(ZoneId.of("Europe/Istanbul"));

        public WeatherResponse getWeather(String city) {
            String url = String.format("%s?q=%s&appid=%s&units=metric", apiUrl, city, apiKey);
            Map<String, Object> response = restTemplate.getForObject(url, Map.class);

            WeatherResponse weather = new WeatherResponse();
            weather.setCity(city);

            Map<String, Object> main = (Map<String, Object>) response.get("main");
            List<Map<String, Object>> weatherList = (List<Map<String, Object>>) response.get("weather");
            Map<String, Object> sys = (Map<String, Object>) response.get("sys");
            Map<String, Object> coord = (Map<String, Object>) response.get("coord");

            weather.setTemperature(((Number) main.get("temp")).doubleValue());
            weather.setDescription((String) weatherList.get(0).get("description"));
            weather.setLat(((Number) coord.get("lat")).doubleValue());
            weather.setLon(((Number) coord.get("lon")).doubleValue());

            long sunriseUnix = ((Number) sys.get("sunrise")).longValue();
            long sunsetUnix = ((Number) sys.get("sunset")).longValue();
            weather.setSunrise(TIME_FORMATTER.format(Instant.ofEpochSecond(sunriseUnix)));
            weather.setSunset(TIME_FORMATTER.format(Instant.ofEpochSecond(sunsetUnix)));

            return weather;
        }
}
