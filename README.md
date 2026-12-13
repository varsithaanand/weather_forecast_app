# 🌤️ Weather Forecast App

A desktop Weather Forecast Application built using **Java Swing** that fetches real-time weather information using the **OpenWeatherMap API**.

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

## 📦 Download

A runnable release is available from the **GitHub Releases** section.

Download:

```text
weather-app-1.0.0.zip
```

Extract the ZIP file and run the JAR after setting your `OPENWEATHER_API_KEY` environment variable.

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
