# Weather Data Management System - API Documentation

## Project Overview
A comprehensive weather data management system for Delhi weather forecast data covering nearly two decades (20 years).

## Technology Stack
- **Framework**: Spring Boot 4.0.3
- **Database**: MySQL 8.0
- **Java Version**: 17
- **Build Tool**: Maven
- **CSV Processing**: OpenCSV 5.8

## Database Configuration
Update `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/weather_db
spring.datasource.username=root
spring.datasource.password=your_password
```

## Project Structure

```
src/main/java/com/example/demo/
├── model/
│   └── Weather.java              # Entity class for weather data
├── repository/
│   └── WeatherRepository.java    # Data access layer with custom queries
├── service/
│   ├── WeatherService.java       # Business logic for weather operations
│   └── CSVProcessorService.java  # CSV file processing logic
├── controller/
│   ├── WeatherController.java    # REST endpoints for weather data
│   └── CSVUploadController.java  # CSV upload endpoints
└── IntershipApplication.java     # Spring Boot main application
```

## REST API Endpoints

### 1. Weather Data Retrieval

#### Get All Weather Data
```
GET /api/weather
Response: List of all weather records
```

#### Get Weather by Specific Date
```
GET /api/weather/date/{date}
Parameter: date (format: yyyy-MM-dd)
Example: GET /api/weather/date/2005-01-15
```

#### Get Weather by Month (Across 20 Years)
```
GET /api/weather/month/{month}
Parameter: month (1-12)
Example: GET /api/weather/month/1
Description: Returns all data for specified month across entire 20-year span
```

#### Get Weather by Month and Year
```
GET /api/weather/month/{month}/year/{year}
Parameters: month (1-12), year
Example: GET /api/weather/month/3/year/2015
```

#### Get Weather by Year
```
GET /api/weather/year/{year}
Parameter: year
Example: GET /api/weather/year/2010
```

#### Get Weather Within Date Range
```
GET /api/weather/range?startDate=yyyy-MM-dd&endDate=yyyy-MM-dd
Example: GET /api/weather/range?startDate=2005-01-01&endDate=2005-12-31
```

### 2. Weather Details with Filtering

#### Get Weather Details for Month/Date (20-Year Span)
```
GET /api/weather/details?month=1&day=15
Parameters: 
  - month (required): 1-12
  - day (optional): 1-31
Response: weather condition, temperature, humidity, pressure for specified month across all years
```

### 3. Temperature Statistics

#### Get Temperature Statistics for Specific Month and Year
```
GET /api/weather/statistics/month/{month}/year/{year}
Parameters: month (1-12), year
Response: {
    "month": 1,
    "year": 2005,
    "highTemperature": 28.3,
    "lowTemperature": 23.9,
    "medianTemperature": 25.5,
    "averageTemperature": 25.52,
    "dataPoints": 5
}
```

#### Get Temperature Statistics for All Months in a Year
```
GET /api/weather/statistics/year/{year}
Parameter: year
Response: Array of statistics for all 12 months
```

#### Get Weather Conditions Summary
```
GET /api/weather/conditions/month/{month}/year/{year}
Parameters: month (1-12), year
Response: {
    "Sunny": 10,
    "Rainy": 5,
    "Cloudy": 8
}
```

### 4. Data Management

#### Create Single Weather Record
```
POST /api/weather
Content-Type: application/json
Body: {
    "date": "2005-01-15",
    "temperature": 25.5,
    "humidity": 60.0,
    "pressure": 1013.25,
    "weatherCondition": "Sunny",
    "heatIndex": 28.3
}
```

#### Batch Create Weather Records
```
POST /api/weather/batch
Content-Type: application/json
Body: [
    {
        "date": "2005-01-15",
        "temperature": 25.5,
        "humidity": 60.0,
        "pressure": 1013.25,
        "weatherCondition": "Sunny",
        "heatIndex": 28.3
    },
    ...
]
```

#### Update Weather Record
```
PUT /api/weather/{id}
Content-Type: application/json
Parameter: id (weather record ID)
Body: Updated weather object
```

#### Delete Weather Record
```
DELETE /api/weather/{id}
Parameter: id (weather record ID)
```

### 5. CSV File Upload

#### Upload Weather Data CSV
```
POST /api/weather/csv/upload
Content-Type: multipart/form-data
Parameters: file (CSV file)

Expected CSV Format:
date,temperature,humidity,pressure,weatherCondition,heatIndex
2005-01-01,25.5,60.0,1013.25,Sunny,28.3
2005-01-02,26.2,58.5,1012.80,Rainy,29.1
```

#### Get Sample CSV Format
```
GET /api/weather/csv/sample
Response: Sample CSV structure and column descriptions
```

#### Get CSV Upload Instructions
```
GET /api/weather/csv/instructions
Response: Step-by-step instructions for CSV file preparation
```

### 6. Utility Endpoints

#### Get Total Weather Records Count
```
GET /api/weather/count
Response: {"totalRecords": 7300}
```

#### Health Check
```
GET /api/weather/health
Response: {"status": "Weather API is running"}
```

## Entity Model (Weather)

```
Weather {
    id: Long (Primary Key)
    date: LocalDate (yyyy-MM-dd)
    temperature: Double (°C)
    humidity: Double (%)
    pressure: Double (hPa)
    weatherCondition: String (e.g., Sunny, Rainy, Cloudy)
    heatIndex: Double (°C)
    month: Integer (1-12, auto-extracted)
    year: Integer (auto-extracted)
}
```

## Running the Application

### Prerequisites
1. MySQL Server running on localhost:3306
2. Database `weather_db` created (auto-created if enabled)

### Start the Application
```
cd d:\intern\demo
mvn spring-boot:run
```

### Access the API
```
http://localhost:8080/api/weather
```

## CSV File Upload Example

### Using cURL
```bash
curl -F "file=@sample_weather_data.csv" http://localhost:8080/api/weather/csv/upload
```

### Using Postman
1. Select POST method
2. URL: `http://localhost:8080/api/weather/csv/upload`
3. Go to Body → form-data
4. Key: `file`, Value: Select CSV file
5. Click Send

## Sample CSV Format
Included: `sample_weather_data.csv` in project root

## Key Features

✅ **Data Processing & Storage**
- CSV file import and processing
- Modular service-based architecture
- Batch data operations
- Date range queries

✅ **API Features**
- Weather details retrieval for specific month/date across 20-year span
- Temperature statistics (high, median, low) for any month/year
- Weather condition summaries
- Flexible filtering and querying

✅ **Authentication**
- Spring Security integrated (can be configured as needed)

## Error Handling
All endpoints return appropriate HTTP status codes:
- 200 OK: Successful retrieval
- 201 Created: Successful creation
- 204 No Content: Successful deletion
- 400 Bad Request: Invalid parameters
- 404 Not Found: Record not found
- 500 Internal Server Error: Server error

## Future Enhancements
- Authentication & Authorization
- Data export (JSON, CSV)
- Advanced analytics
- Caching for performance
- API Rate Limiting
- Swagger/OpenAPI documentation
