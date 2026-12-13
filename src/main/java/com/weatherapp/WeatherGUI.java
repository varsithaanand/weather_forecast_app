package com.weatherapp;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;


import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.formdev.flatlaf.FlatDarkLaf;

public class WeatherGUI extends JFrame {
    private final JTextField cityField = new JTextField();
    private final JButton searchButton = new JButton("Search");
    private final JLabel cityLabel = new JLabel("Search for a city");
    private final JLabel conditionLabel = new JLabel("Enter a city to see the latest weather");
    private final JLabel tempLabel = new JLabel("--°F");
    private final JLabel humidityValue = new JLabel("--%");
    private final JLabel feelsLikeValue = new JLabel("--°F");
    private final JLabel windValue = new JLabel("-- mph");
    private final JLabel pressureValue = new JLabel("-- hPa");
    private final JLabel visibilityValue = new JLabel("-- mi");
    private final JLabel sunriseValue = new JLabel("--");
    private final JLabel sunsetValue = new JLabel("--");
    private final JLabel statusLabel = new JLabel("Ready. Enter a city and search.");
    private final JLabel weatherIconLabel = new JLabel("☁");

    private final Color background = new Color(14, 22, 38);
    private final Color card = new Color(24, 35, 55);
    private final Color cardLight = new Color(31, 45, 69);
    private final Color accent = new Color(76, 175, 245);
    private final Color textPrimary = new Color(245, 248, 252);
    private final Color textSecondary = new Color(170, 185, 205);

    private final DecimalFormat numberFormat = new DecimalFormat("0.0");

    public WeatherGUI() {
        setTitle("Weather App");
        setSize(980, 650);
        setMinimumSize(new Dimension(850, 570));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        buildUI();

        searchButton.addActionListener(e -> searchWeather());
        cityField.addActionListener(e -> searchWeather());
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(background);
        setContentPane(root);

        root.add(createSidebar(), BorderLayout.WEST);
        root.add(createMainContent(), BorderLayout.CENTER);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(210, 0));
        sidebar.setBackground(new Color(18, 30, 52));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(30, 22, 25, 22));

        JLabel logo = new JLabel("☁  WEATHER");
        logo.setFont(new Font("SansSerif", Font.BOLD, 19));
        logo.setForeground(textPrimary);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Forecast Dashboard");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        subtitle.setForeground(textSecondary);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(6));
        sidebar.add(subtitle);
        sidebar.add(Box.createVerticalStrut(55));

        JLabel current = new JLabel("CURRENT WEATHER");
        current.setFont(new Font("SansSerif", Font.BOLD, 11));
        current.setForeground(accent);
        current.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(current);
        sidebar.add(Box.createVerticalStrut(14));

        JLabel info = new JLabel(
                "<html><div style='width:150px;'>"
                        + "Search any city to view<br>"
                        + "temperature, humidity,<br>"
                        + "wind, pressure and more."
                        + "</div></html>"
        );
        info.setFont(new Font("SansSerif", Font.PLAIN, 13));
        info.setForeground(textSecondary);
        info.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(info);

        sidebar.add(Box.createVerticalGlue());

        JLabel source = new JLabel("Powered by OpenWeatherMap");
        source.setFont(new Font("SansSerif", Font.PLAIN, 10));
        source.setForeground(new Color(125, 145, 170));
        source.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(source);

        return sidebar;
    }

    private JPanel createMainContent() {
        JPanel content = new JPanel();
        content.setBackground(background);
        content.setLayout(new BorderLayout(0, 18));
        content.setBorder(new EmptyBorder(28, 30, 24, 30));

        JPanel top = new JPanel(new BorderLayout(18, 0));
        top.setOpaque(false);

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("Weather Overview");
        heading.setFont(new Font("SansSerif", Font.BOLD, 27));
        heading.setForeground(textPrimary);

        JLabel subheading = new JLabel("Get current weather conditions for any city.");
        subheading.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subheading.setForeground(textSecondary);

        titlePanel.add(heading);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subheading);

        JPanel searchPanel = new JPanel(new BorderLayout(8, 0));
        searchPanel.setOpaque(false);

        cityField.setPreferredSize(new Dimension(210, 42));
        cityField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        cityField.putClientProperty("JTextField.placeholderText", "Enter city name");
        cityField.putClientProperty("JComponent.roundRect", true);

        searchButton.setPreferredSize(new Dimension(95, 42));
        searchButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        searchButton.setBackground(accent);
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);
        searchButton.putClientProperty("JButton.buttonType", "roundRect");

        searchPanel.add(cityField, BorderLayout.CENTER);
        searchPanel.add(searchButton, BorderLayout.EAST);

        top.add(titlePanel, BorderLayout.CENTER);
        top.add(searchPanel, BorderLayout.EAST);

        JPanel center = new JPanel(new BorderLayout(0, 16));
        center.setOpaque(false);
        center.add(createWeatherCard(), BorderLayout.NORTH);
        center.add(createMetricsPanel(), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        statusLabel.setForeground(textSecondary);
        bottom.add(statusLabel, BorderLayout.WEST);

        content.add(top, BorderLayout.NORTH);
        content.add(center, BorderLayout.CENTER);
        content.add(bottom, BorderLayout.SOUTH);

        return content;
    }

    private JPanel createWeatherCard() {
        JPanel cardPanel = new JPanel(new BorderLayout(20, 0));
        cardPanel.setBackground(card);
        cardPanel.setBorder(new EmptyBorder(22, 25, 22, 25));

        JPanel left = new JPanel();
        left.setOpaque(false);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));

        cityLabel.setFont(new Font("SansSerif", Font.BOLD, 23));
        cityLabel.setForeground(textPrimary);

        conditionLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        conditionLabel.setForeground(textSecondary);

        left.add(cityLabel);
        left.add(Box.createVerticalStrut(8));
        left.add(conditionLabel);

        JPanel temperaturePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        temperaturePanel.setOpaque(false);

        weatherIconLabel.setFont(new Font("SansSerif", Font.PLAIN, 48));
        tempLabel.setFont(new Font("SansSerif", Font.BOLD, 48));
        tempLabel.setForeground(textPrimary);

        temperaturePanel.add(weatherIconLabel);
        temperaturePanel.add(tempLabel);

        left.add(Box.createVerticalStrut(12));
        left.add(temperaturePanel);

        JLabel unit = new JLabel("Temperature shown in Fahrenheit");
        unit.setFont(new Font("SansSerif", Font.PLAIN, 11));
        unit.setForeground(new Color(135, 155, 180));
        left.add(unit);

        cardPanel.add(left, BorderLayout.CENTER);

        JPanel badge = new JPanel(new GridBagLayout());
        badge.setBackground(cardLight);
        badge.setPreferredSize(new Dimension(150, 95));

        JLabel badgeText = new JLabel("<html><center>LIVE<br>WEATHER DATA</center></html>");
        badgeText.setFont(new Font("SansSerif", Font.BOLD, 12));
        badgeText.setForeground(accent);
        badge.add(badgeText);

        cardPanel.add(badge, BorderLayout.EAST);

        return cardPanel;
    }

    private JPanel createMetricsPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 4, 12, 12));
        panel.setOpaque(false);

        panel.add(createMetricCard("Humidity", humidityValue));
        panel.add(createMetricCard("Feels Like", feelsLikeValue));
        panel.add(createMetricCard("Wind", windValue));
        panel.add(createMetricCard("Pressure", pressureValue));
        panel.add(createMetricCard("Visibility", visibilityValue));
        panel.add(createMetricCard("Sunrise", sunriseValue));
        panel.add(createMetricCard("Sunset", sunsetValue));

        JPanel note = new JPanel(new BorderLayout());
        note.setBackground(card);
        note.setBorder(new EmptyBorder(12, 14, 12, 14));
        JLabel label = new JLabel("<html><b>Tip</b><br>Search another city anytime.</html>");
        label.setFont(new Font("SansSerif", Font.PLAIN, 11));
        label.setForeground(textSecondary);
        note.add(label);
        panel.add(note);

        return panel;
    }

    private JPanel createMetricCard(String title, JLabel valueLabel) {
        JPanel panel = new JPanel();
        panel.setBackground(card);
        panel.setBorder(new EmptyBorder(13, 15, 13, 15));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel(title.toUpperCase());
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 10));
        titleLabel.setForeground(new Color(125, 150, 180));

        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        valueLabel.setForeground(textPrimary);

        panel.add(titleLabel);
        panel.add(Box.createVerticalGlue());
        panel.add(valueLabel);

        return panel;
    }

    private void searchWeather() {
        String city = cityField.getText().trim();

        if (city.isEmpty()) {
            statusLabel.setText("Please enter a city name.");
            statusLabel.setForeground(new Color(255, 190, 80));
            cityField.requestFocusInWindow();
            return;
        }

        searchButton.setEnabled(false);
        statusLabel.setText("Fetching weather for " + city + "...");
        statusLabel.setForeground(textSecondary);

        SwingWorker<WeatherData, Void> worker = new SwingWorker<WeatherData, Void>() {
            @Override
            protected WeatherData doInBackground() throws Exception {
                return new WeatherService().fetchWeather(city);
            }

            @Override
            protected void done() {
                try {
                    updateWeather(get());
                    statusLabel.setText("Weather updated successfully.");
                    statusLabel.setForeground(new Color(110, 220, 160));
                } catch (Exception ex) {
                    resetWeather();
                    String message = ex.getCause() != null
                            ? ex.getCause().getMessage()
                            : ex.getMessage();

                    if (message != null && message.toLowerCase().contains("missing")) {
                        statusLabel.setText("API key is missing. Set OPENWEATHER_API_KEY and restart.");
                    } else if (message != null && message.toLowerCase().contains("invalid")) {
                        statusLabel.setText("Invalid OpenWeatherMap API key.");
                    } else if (message != null && message.toLowerCase().contains("not found")) {
                        statusLabel.setText("City not found. Please check the city name.");
                    } else {
                        statusLabel.setText("Unable to fetch weather. Check your internet connection.");
                    }

                    statusLabel.setForeground(new Color(255, 120, 120));
                } finally {
                    searchButton.setEnabled(true);
                }
            }
        };

        worker.execute();
    }

    private void updateWeather(WeatherData data) {
        WeatherData.Main main = data.getMain();

        cityLabel.setText(data.getName());
        tempLabel.setText(numberFormat.format(main.getTemp()) + "°F");
        humidityValue.setText(main.getHumidity() + "%");
        feelsLikeValue.setText(numberFormat.format(main.getFeelsLike()) + "°F");
        pressureValue.setText(main.getPressure() + " hPa");

        if (data.getWind() != null) {
            windValue.setText(numberFormat.format(data.getWind().getSpeed()) + " mph");
        }

        double visibilityMiles = data.getVisibility() / 1609.344;
        visibilityValue.setText(numberFormat.format(visibilityMiles) + " mi");

        if (data.getSys() != null) {
            sunriseValue.setText(formatTime(data.getSys().getSunrise()));
            sunsetValue.setText(formatTime(data.getSys().getSunset()));
        }

        if (data.getWeather() != null && data.getWeather().length > 0) {
            WeatherData.Weather weather = data.getWeather()[0];
            String description = weather.getDescription();
            conditionLabel.setText(capitalize(description));
            weatherIconLabel.setText(iconFor(weather.getMain()));
        }
    }

    private void resetWeather() {
        cityLabel.setText("Weather unavailable");
        conditionLabel.setText("Please try again");
        tempLabel.setText("--°F");
        humidityValue.setText("--%");
        feelsLikeValue.setText("--°F");
        windValue.setText("-- mph");
        pressureValue.setText("-- hPa");
        visibilityValue.setText("-- mi");
        sunriseValue.setText("--");
        sunsetValue.setText("--");
        weatherIconLabel.setText("☁");
    }

    private String formatTime(long unixSeconds) {
    return new SimpleDateFormat("hh:mm a").format(new Date(unixSeconds * 1000));
}

private String capitalize(String value) {
    if (value == null || value.trim().isEmpty()) {
        return "Current conditions";
    }
    return Character.toUpperCase(value.charAt(0)) + value.substring(1);
}

private String iconFor(String condition) {
    if (condition == null) {
        return "☁";
    }

    switch (condition.toLowerCase()) {
        case "clear":
            return "☀";

        case "clouds":
            return "☁";

        case "rain":
        case "drizzle":
            return "☂";

        case "thunderstorm":
            return "⚡";

        case "snow":
            return "❄";

        case "mist":
        case "smoke":
        case "haze":
        case "dust":
        case "fog":
        case "sand":
        case "ash":
        case "squall":
        case "tornado":
            return "≋";

        default:
            return "☁";
    }
}

public static void applyLookAndFeel() {
    try {
        FlatDarkLaf.setup();
    } catch (Exception ignored) {
        // If FlatLaf cannot load, Swing's default look and feel is used.
    }
}}