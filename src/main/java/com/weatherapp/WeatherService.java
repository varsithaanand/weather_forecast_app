package com.weatherapp;

import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

public class WeatherService {

    private static final String API_KEY_ENV = "OPENWEATHER_API_KEY";

    public WeatherData fetchWeather(String city) throws Exception {

        String apiKey = System.getenv(API_KEY_ENV);

        if (apiKey == null || apiKey.trim().isEmpty()) {
            throw new IllegalStateException(
                "OpenWeatherMap API key is missing. Set the OPENWEATHER_API_KEY environment variable."
            );
        }

        String encodedCity = URLEncoder.encode(city.trim(), "UTF-8");

        String urlString = "https://api.openweathermap.org/data/2.5/weather?q="
                + encodedCity
                + "&appid=" + apiKey
                + "&units=imperial";

        URL url = new URL(urlString);HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        connection.setRequestMethod("GET");
        connection.setRequestProperty("Accept", "application/json");
        connection.setConnectTimeout(10000);
        connection.setReadTimeout(10000);

        int statusCode = connection.getResponseCode();

        InputStream inputStream;

        if (statusCode >= 200 && statusCode < 300) {
            inputStream = connection.getInputStream();
        } else {
            inputStream = connection.getErrorStream();
        }

        String responseBody = readResponse(inputStream);

        connection.disconnect();

        if (statusCode == 200) {
            return new Gson().fromJson(responseBody, WeatherData.class);
        }

        if (statusCode == 401) {
            throw new Exception("Invalid OpenWeatherMap API key.");
        }

        if (statusCode == 404) {
            throw new Exception("City not found.");
        }

        throw new Exception("Weather service returned HTTP " + statusCode + ".");
    }

    private String readResponse(InputStream inputStream) throws Exception {

        if (inputStream == null) {
            return "";
        }

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(inputStream, "UTF-8")
        );

        StringBuilder response = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            response.append(line);
        }

        reader.close();

        return response.toString();
    }
}
