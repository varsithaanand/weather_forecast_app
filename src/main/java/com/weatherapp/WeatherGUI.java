package com.weatherapp;

import javax.swing.*;
import java.awt.*;
import java.net.URI;
import java.net.URL;
import java.net.MalformedURLException;
import java.net.URISyntaxException;

public class WeatherGUI extends JFrame {
    private JTextField cityField = new JTextField(15);
    private JButton searchButton = new JButton("Search");
    private JLabel tempLabel = new JLabel("Temp: ---");
    private JLabel humidityLabel = new JLabel("Humidity: ---");
    private JLabel statusLabel = new JLabel("Enter a city.");

    public WeatherGUI() {
        setTitle("Weather App");
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 1. Sidebar (Left)
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(200, getHeight()));
        sidebar.setBackground(new Color(20, 40, 80));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.add(Box.createVerticalStrut(20));

        // Icon Loading Logic
        try {
            URI uri = new URI("https://i.pinimg.com/474x/df/9f/85/df9f856635362ad70f54f1160ac53d5c.jpg");
            URL imageUrl = uri.toURL();
            ImageIcon icon = new ImageIcon(imageUrl);
            Image scaledIcon = icon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
            
            JLabel title = new JLabel(" Weather App");
            title.setIcon(new ImageIcon(scaledIcon));
            title.setForeground(Color.WHITE);
            title.setAlignmentX(Component.CENTER_ALIGNMENT);
            sidebar.add(title);
        } catch (URISyntaxException | MalformedURLException e) {
            JLabel title = new JLabel("Weather App");
            title.setForeground(Color.WHITE);
            title.setAlignmentX(Component.CENTER_ALIGNMENT);
            sidebar.add(title);
        }
        
        add(sidebar, BorderLayout.WEST);

        // 2. Main Content (Center)
        JPanel mainContent = new JPanel();
        mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.Y_AXIS));
        mainContent.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Input Section
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        inputPanel.add(new JLabel("City:"));
        inputPanel.add(cityField);
        inputPanel.add(searchButton);

        // Results Section
        JPanel resultPanel = new JPanel(new GridLayout(2, 1, 5, 10));
        resultPanel.setBorder(BorderFactory.createTitledBorder("Current Weather"));
        resultPanel.add(tempLabel);
        resultPanel.add(humidityLabel);

        mainContent.add(inputPanel);
        mainContent.add(Box.createVerticalStrut(20));
        mainContent.add(resultPanel);
        mainContent.add(Box.createVerticalStrut(20));
        mainContent.add(statusLabel);

        add(mainContent, BorderLayout.CENTER);

        // Search Button Logic
        searchButton.addActionListener(e -> {
            String city = cityField.getText();
            if (city.isEmpty()) {
                statusLabel.setText("Please enter a city name.");
            } else {
                try {
                    WeatherService service = new WeatherService();
                    WeatherData data = service.fetchWeather(city);
                    
                    tempLabel.setText("Temp: " + data.getMain().getTemp() + " °F");
                    humidityLabel.setText("Humidity: " + data.getMain().getHumidity() + "%");
                    statusLabel.setText("Weather for: " + data.getName());
                    
                } catch (Exception ex) {
                    tempLabel.setText("---");
                    humidityLabel.setText("Humidity: ---");
                    statusLabel.setText("Error: City not found!");
                }
            }
        });
    }
}