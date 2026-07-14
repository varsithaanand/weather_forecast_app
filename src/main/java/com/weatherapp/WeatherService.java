package com.weatherapp;

import com.google.gson.Gson;
import java.net.URI;
import java.net.http.*;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
public class WeatherService {
    // Paste your copied key between these quotes
    private static final String API_KEY = "33e611d2820287b958f1d81ba743d7ab";

    public WeatherData fetchWeather(String city) throws Exception {
        
String encodedCity = URLEncoder.encode(city, StandardCharsets.UTF_8);
String url = "https://api.openweathermap.org/data/2.5/weather?q=" + encodedCity + "&appid=" + API_KEY + "&units=imperial";
        
        
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).build();
        
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        
        if (response.statusCode() == 200) {
            return new Gson().fromJson(response.body(), WeatherData.class);
        } else {
            throw new Exception("City not found or API error.");
        }
    }
}