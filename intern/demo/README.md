# Weather Data Management System - Quick Start Guide

## 📋 Project Summary

A comprehensive backend API for managing and analyzing weather forecast data for Delhi covering 20 years (2005-2024).

**Developed with Spring Boot 4.0.3, MySQL, and Java 17**

## ✨ Features Implemented

### 1. Data Processing & Storage
- ✅ CSV file upload and processing
- ✅ Batch data import capabilities
- ✅ Modular service-based architecture
- ✅ Efficient database storage with indexed queries

### 2. Weather Data API
- ✅ Retrieve weather details (temperature, humidity, pressure, condition) for specific month/date across 20-year span
- ✅ Temperature statistics for any month/year:
  - High temperature
  - Low temperature
  - Median temperature
  - Average temperature
- ✅ Weather condition summaries
- ✅ Date range filtering
- ✅ Year-based queries

## 🚀 Quick Start

### Step 1: Database Setup
```sql
-- MySQL should be running on localhost:3306
-- Database will be auto-created if enabled in application.properties
```

### Step 2: Configure Database Connection
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/weather_db
spring.datasource.username=root
spring.datasource.password=your_password
```

### Step 3: Build Project
```bash
cd d:\intern\demo
mvn clean install -DskipTests
```

### Step 4: Run Application
```bash
mvn spring-boot:run
```

The API will be available at: `http://localhost:8080/api/weather`

## 📁 Project Structure

```
src/main/java/com/example/demo/
├── model/
│   └── Weather.java              # Weather entity with all required fields
├── repository/
│   └── WeatherRepository.java    # Custom queries for data access
├── service/
│   ├── WeatherService.java       # Business logic (statistics, filtering)
│   └── CSVProcessorService.java  # CSV processing logic
├── controller/
│   ├── WeatherController.java    # REST API endpoints
│   └── CSVUploadController.java  # CSV upload endpoints
└── IntershipApplication.java
```

## 🔌 API Quick Reference

### Weather Details (20-Year Span)
```bash
# Get weather for January across all 20 years
GET /api/weather/month/1

# Get weather for specific day of month across all years
GET /api/weather/details?month=1&day=15

# Get weather for specific date
GET /api/weather/date/2005-01-15
```

### Temperature Statistics
```bash
# Get high/median/low temperature for March 2015
GET /api/weather/statistics/month/3/year/2015

# Get statistics for all months in 2015
GET /api/weather/statistics/year/2015
```

### Data Management
```bash
# Create new weather record
POST /api/weather
Body: {
    "date": "2005-01-15",
    "temperature": 25.5,
    "humidity": 60.0,
    "pressure": 1013.25,
    "weatherCondition": "Sunny",
    "heatIndex": 28.3
}

# Upload CSV file with weather data
POST /api/weather/csv/upload
(multipart/form-data with file=weather_data.csv)
```

## 📊 Expected CSV Format

```
date,temperature,humidity,pressure,weatherCondition,heatIndex
2005-01-01,25.5,60.0,1013.25,Sunny,28.3
2005-01-02,26.2,58.5,1012.80,Rainy,29.1
2005-01-03,24.8,62.0,1014.10,Cloudy,27.5
```

Sample file: `sample_weather_data.csv` included in project root

## 🛠 Tech Stack

| Technology | Version |
|-----------|---------|
| Java | 17 |
| Spring Boot | 4.0.3 |
| MySQL | 8.0+ |
| Maven | 3.6+ |
| OpenCSV | 5.8 |

## 📝 API Endpoints Summary

| Method | Endpoint | Purpose |
|--------|----------|---------|
| GET | `/api/weather` | Get all weather data |
| GET | `/api/weather/date/{date}` | Get weather for specific date |
| GET | `/api/weather/month/{month}` | Get weather for month (20-year span) |
| GET | `/api/weather/month/{month}/year/{year}` | Get weather for month/year |
| GET | `/api/weather/year/{year}` | Get weather for specific year |
| GET | `/api/weather/statistics/month/{month}/year/{year}` | Temperature statistics |
| GET | `/api/weather/statistics/year/{year}` | All month statistics for year |
| POST | `/api/weather` | Create weather record |
| POST | `/api/weather/batch` | Batch create records |
| POST | `/api/weather/csv/upload` | Upload CSV file |
| PUT | `/api/weather/{id}` | Update weather record |
| DELETE | `/api/weather/{id}` | Delete weather record |

## ✅ Build Status

```
[INFO] Building Intership 0.0.1-SNAPSHOT
[INFO] Compiling 11 source files
[INFO] BUILD SUCCESS
```

## 📖 Full Documentation

See `API_DOCUMENTATION.md` for detailed API documentation and examples.

## 🧪 Testing the API

### Using cURL
```bash
# Get all weather for January
curl http://localhost:8080/api/weather/month/1

# Get temperature statistics for January 2015
curl http://localhost:8080/api/weather/statistics/month/1/year/2015

# Upload CSV file
curl -F "file=@sample_weather_data.csv" http://localhost:8080/api/weather/csv/upload
```

### Using Postman
1. Import the API endpoints
2. Set base URL: `http://localhost:8080/api/weather`
3. Try different endpoints with month/year parameters

## 🎯 Next Steps

1. ✅ Ensure MySQL is running
2. ✅ Configure database connection in `application.properties`
3. ✅ Build and run the application
4. ✅ Upload your weather data CSV file
5. ✅ Start querying the API

## 📞 Support

For API documentation and detailed examples, refer to:
- `API_DOCUMENTATION.md` - Complete API reference
- `sample_weather_data.csv` - Sample CSV format

## License

This project is developed for educational purposes.
