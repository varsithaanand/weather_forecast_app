package com.weatherapp;

import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        WeatherGUI.applyLookAndFeel();

        SwingUtilities.invokeLater(() -> {
            new WeatherGUI().setVisible(true);
        });
    }
}
