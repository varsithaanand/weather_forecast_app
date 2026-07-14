package com.weatherapp;

public class WeatherData {
    private Main main;
    private Wind wind;      // Added for Wind Speed
    private Sys sys;        // Added for Sunrise/Sunset
    private String name;
    private int visibility; // Added for Visibility

    public Main getMain() { return main; }
    public Wind getWind() { return wind; }
    public Sys getSys() { return sys; }
    public String getName() { return name; }
    public int getVisibility() { return visibility; }

    public static class Main {
        private double temp;
        private int humidity;
        private int pressure; // Added for Pressure

        public double getTemp() { return temp; }
        public int getHumidity() { return humidity; }
        public int getPressure() { return pressure; }
    }

    public static class Wind {
        private double speed;
        public double getSpeed() { return speed; }
    }

    public static class Sys {
        private long sunrise;
        private long sunset;
        public long getSunrise() { return sunrise; }
        public long getSunset() { return sunset; }
    }
}