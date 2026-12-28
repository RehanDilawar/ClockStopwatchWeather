# Clock, Stopwatch & Weather

<div align="center">

![Java](https://img.shields.io/badge/Java-Swing-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Weather](https://img.shields.io/badge/Weather-Open--Meteo-00A67E?style=for-the-badge&logo=openstreetmap&logoColor=white)
![Platform](https://img.shields.io/badge/Platform-Windows%20%7C%20Linux%20%7C%20macOS-4C566A?style=for-the-badge&logo=linux&logoColor=white)
![Status](https://img.shields.io/badge/Status-Active-brightgreen?style=for-the-badge&logo=checkmarx&logoColor=white)

**A clean desktop dashboard with a live digital clock, precision stopwatch, lap tracking, and live Pakistani city weather.**

<img src="images/General.png" alt="Clock, Stopwatch and Weather application overview" width="520">

</div>

---

## ✨ Features

### 🕒 Digital Clock
- Updates every second
- 12-hour time format with AM/PM
- Full date display with weekday

### ⏱️ Stopwatch
- Tenths-of-a-second precision
- Start, stop, lap, and reset controls
- Lap split and cumulative total times
- Newest laps appear first

### 🌤️ Live Weather
- Powered by the Open-Meteo API
- Nine supported Pakistani cities
- Current temperature and weather condition
- Loading and network error feedback

### 🎨 Desktop Interface
- Compact 450 × 600 Swing window
- Dark, high-contrast theme
- Green clock, blue stopwatch, and amber weather accents

---

## 🖼️ Screenshots

<table>
  <tr>
    <td align="center" width="50%">
      <strong>Main Dashboard</strong><br><br>
      <img src="images/General.png" alt="Main dashboard" width="360">
    </td>
    <td align="center" width="50%">
      <strong>Lap Tracking</strong><br><br>
      <img src="images/Laps.png" alt="Stopwatch lap tracking" width="360">
    </td>
  </tr>
  <tr>
    <td align="center" colspan="2">
      <strong>City Selection</strong><br><br>
      <img src="images/Dropdown.png" alt="Weather city dropdown" width="360">
    </td>
  </tr>
</table>

---

## 🏙️ Supported Cities

| City | City | City |
|---|---|---|
| Karachi | Multan | Islamabad |
| Lahore | Peshawar | Hyderabad |
| Skardu | Muzaffarabad | Quetta |

---

## 🚀 Getting Started

### Requirements

- Java Development Kit (JDK) 11 or newer
- Internet connection for live weather data

### Option 1: Run the packaged JAR

Download `ClockStopwatchWeather.jar` from the [**Releases**](https://github.com/RehanDilawar/ClockStopwatchWeather/releases/) tab of this repository, then run:

```bash
java -jar ClockStopwatchWeather.jar
```

You can also double-click `ClockStopwatchWeather.jar` if Java is associated with JAR files.

### Option 2: Run from source

```bash
javac -d bin src/*.java
java -cp bin ClockStopwatchWeather
```

### Option 3: Run in VS Code

1. Open the project in Visual Studio Code.
2. Install the **Extension Pack for Java**.
3. Open `src/ClockStopwatchWeather.java`.
4. Select **Run Java** above the `main` method.

---

## 🧩 Project Structure

```text
ClockStopwatchWeather/
├── src/
│   ├── ClockStopwatchWeather.java  # Main application window
│   ├── ClockPanel.java             # Live digital clock
│   ├── StopwatchPanel.java         # Stopwatch and lap controls
│   ├── WeatherPanel.java           # City selector and weather UI
│   └── WeatherService.java         # Open-Meteo API integration
├── images/                         # Application screenshots
└── README.md
```

*(Compiled `bin/` classes and the executable `ClockStopwatchWeather.jar` are excluded via `.gitignore`; grab the pre-built `.jar` from [**Releases**.](https://github.com/RehanDilawar/ClockStopwatchWeather/releases/))*

---

## 🔧 How It Works

- The clock uses `LocalTime`, `LocalDate`, and a one-second `javax.swing.Timer`.
- The stopwatch tracks elapsed milliseconds in a timer updated every 100 ms.
- Lap entries calculate both split time and cumulative total time.
- Weather requests are made through `HttpURLConnection`.
- The app fetches temperature and weather-code data from the Open-Meteo forecast API.
- A background thread prevents network requests from freezing the interface.

---

## 🌐 Weather API

Weather data is provided by [Open-Meteo](https://open-meteo.com/).

The app requests the current temperature and weather code for the selected city. If the network is unavailable or a city request fails, the interface displays a clear fallback message.

---

## 🛠️ Built With

- Java
- Java Swing
- `java.net.HttpURLConnection`
- Open-Meteo API
- Visual Studio Code

---

## 👥 Authors

- **Rehan Dilawar** — [@RehanDilawar](https://github.com/RehanDilawar)
- **Abdullah Fayaz** — [@itsabdullahfayaz](https://github.com/itsabdullahfayaz)

---

<div align="center">

**Built as a Java OOP desktop project.**

</div>
