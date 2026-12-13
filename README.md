# 🌤️ Weather Forecast App

A desktop Weather Forecast Application built using **Java Swing** that fetches real-time weather information using the **OpenWeatherMap API**.

## 🚀 Deployment / Download

**GitHub Repository:**  
https://github.com/varsithaanand/weather_forecast_app

**Download the latest release:**  
https://github.com/varsithaanand/weather_forecast_app/releases/latest

Download the `weather-app-1.0.0.zip` file from the latest release, extract it, and run the JAR file after setting your OpenWeatherMap API key.

> This is a Java Swing desktop application, so it is distributed as a downloadable application rather than hosted as a web application.

## ✨ Features

- 🌍 Search weather by city name
- 🌡️ Display current temperature
- ☁️ Display weather conditions
- 💧 Display humidity
- 💨 Display wind speed
- 🌅 Display sunrise and sunset times
- 🖥️ Modern dark-themed graphical interface
- 🌐 Real-time weather data using OpenWeatherMap API
- 🔐 API key is securely provided through an environment variable

## 🛠️ Technologies Used

- **Java 8**
- **Java Swing**
- **Maven**
- **Gson**
- **FlatLaf**
- **OpenWeatherMap API**
- **Git & GitHub**

## 📁 Project Structure

```text
weather_forecast_app/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/weatherapp/
│   │   │       ├── App.java
│   │   │       ├── WeatherData.java
│   │   │       ├── WeatherGUI.java
│   │   │       └── WeatherService.java
│   │   │
│   │   └── resources/
│   │
│   └── test/
│       └── java/
│           └── com/weatherapp/
│               └── WeatherServiceTest.java
│
├── pom.xml
├── README.md
└── .gitignore
```

## ⚙️ Requirements

Before running the application, install:

- Java 8 or later
- Maven 3.x
- An OpenWeatherMap API key

## 🔑 API Key Setup

The application does **not** store the API key inside the source code.

### Windows

Open Command Prompt and run:

```cmd
set OPENWEATHER_API_KEY=YOUR_API_KEY
```

Replace `YOUR_API_KEY` with your own OpenWeatherMap API key.

> Never commit or share your API key publicly.

## ▶️ Run Using Maven

Clone the repository:

```cmd
git clone https://github.com/varsithaanand/weather_forecast_app.git
```

Go to the project folder:

```cmd
cd weather_forecast_app
```

Build the project:

```cmd
mvn clean package
```

Run the application:

```cmd
java -jar target\weather-app-1.0-SNAPSHOT.jar
```

## 📦 Download the Application

Visit the latest GitHub Release:

https://github.com/varsithaanand/weather_forecast_app/releases/latest

Download:

```text
weather-app-1.0.0.zip
```

Extract the ZIP file and run:

```cmd
java -jar weather-app-1.0-SNAPSHOT.jar
```

Make sure `OPENWEATHER_API_KEY` is configured before running the application.

## 🧪 Testing

The project includes tests for the weather service.

Run:

```cmd
mvn test
```

## 🚀 Build

To create the application JAR:

```cmd
mvn package
```

The generated JAR will be available inside:

```text
target/
```

## 🔐 Security

The OpenWeatherMap API key is read from the environment variable:

```text
OPENWEATHER_API_KEY
```

The API key is intentionally not included in the GitHub repository or release files.

## 👩‍💻 Author

**Varshitha Anandakumar**

B.Sc. Computer Technology  
KG College of Arts and Science

## 📄 License

This project is created for educational and portfolio purposes.
