package com.weatherapp;

public class WeatherData {
    private Main main;
    private Wind wind;
    private Sys sys;
    private String name;
    private int visibility;
    private Weather[] weather;

    public Main getMain() { return main; }
    public Wind getWind() { return wind; }
    public Sys getSys() { return sys; }
    public String getName() { return name; }
    public int getVisibility() { return visibility; }
    public Weather[] getWeather() { return weather; }

    public static class Main {
        private double temp;
        private double feels_like;
        private int humidity;
        private int pressure;

        public double getTemp() { return temp; }
        public double getFeelsLike() { return feels_like; }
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

    public static class Weather {
        private String main;
        private String description;
        private String icon;

        public String getMain() { return main; }
        public String getDescription() { return description; }
        public String getIcon() { return icon; }
    }
}
