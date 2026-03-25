# Currency Converter Application

A Spring Boot application that converts currency exchange rates using the [swop.cx](https://swop.cx) API.

## Prerequisites

- **Java 26** or later
- **Maven 3.6+** or use the included Maven wrapper
- **API Key** from [swop.cx](https://swop.cx) (free tier available)

## Technology Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Spring Boot | 3.1+    | Application framework |
| Java | 26      | Programming language |
| Maven | 3.6+    | Build tool |
| Lombok | Latest  | Reduce boilerplate code |
| Swagger/OpenAPI | 2.1+    | API documentation |
| JUnit 5 | Latest  | Testing |
| Mockito | Latest  | Mocking for tests |

## Getting Started

### Configuration

1. **Get an API Key**
    - Sign up at [swop.cx](https://swop.cx)
    - Copy your API key from the dashboard

2. **Configure the Application**

   Create or edit `src/main/resources/application.properties`:

   ```properties
   # API Configuration
   swop.api.key=YOUR_API_KEY_HERE
   swop.api.baseurl=https://swop.cx/api/v1

   # Logging
   logging.level.ccapi.currencyconverter=DEBUG
   logging.level.org.springframework.web=INFO
   ```

   Or use environment variables:

   ```bash
   export SWOP_API_KEY=your-api-key-here
   export SWOP_API_BASE_URL=https://swop.cx/api/v1
   ```

### Build the Application

#### Using Maven:

```bash
# Clean and build without running tests
mvn clean package -DskipTests

# Clean and build with tests
mvn clean package

# Build and skip tests
mvn clean install -DskipTests
```

#### Using Maven Wrapper (no Maven installation needed):

```bash
# Linux/Mac
./mvnw clean package

# Windows
mvnw.cmd clean package
```

### Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## Testing

### Run Unit Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=CurrencyServiceTest

# Run specific test method
mvn test -Dtest=CurrencyServiceTest#convert_ValidRequest_ReturnsCorrectConversion
```

### Test Coverage

```bash
# Generate test coverage report
mvn clean test jacoco:report

# Report will be available at:
# target/site/jacoco/index.html
```

## API Documentation

### Base URL
```
http://localhost:8080/api
```

### Endpoints

#### Convert Currency

```http
POST /convert
```

**Request Body:**
```json
{
  "sourceCurrency": "EUR",
  "targetCurrency": "USD",
  "amount": 100.00
}
```

**Validation Rules:**
- `sourceCurrency`: Required, cannot be empty
- `targetCurrency`: Required, cannot be empty
- `amount`: Required, must be positive

**Response (200 OK):**
```json
{
  "sourceCurrency": "EUR",
  "targetCurrency": "USD",
  "originalAmount": 100.00,
  "exchangeRate": 0.85,
  "convertedAmount": 85.00,
  "timestamp": "2024-03-25T10:30:00"
}
```

**Error Responses:**

400 Bad Request - Invalid Input:
```json
{
  "sourceCurrency": "Source currency is required"
}
```

500 Internal Server Error:
```json
{
  "error": "Failed to get exchange rate from USD to EUR"
}
```

### Swagger UI

Access the interactive API documentation at:
```
http://localhost:8080/swagger-ui.html
```

## Docker

### Build Docker Image

```bash
# Build with Docker
docker build -t currency-converter:latest .

# Build with specific tag
docker build -t currency-converter:1.0.0 .
```

### Run with Docker

```bash
# Basic run
docker run -p 8080:8080 \
  -e SWOP_API_KEY="your-api-key-here" \
  currency-converter:latest

# Run with volume for logs
docker run -p 8080:8080 \
  -e SWOP_API_KEY="your-api-key-here" \
  -v $(pwd)/logs:/app/logs \
  currency-converter:latest

# Run in detached mode
docker run -d -p 8080:8080 \
  -e SWOP_API_KEY="your-api-key-here" \
  --name currency-app \
  currency-converter:latest
```

## Logging

Logs are written to:
- Console: Standard output
- File: `logs/currency-converter.log` (if configured)

Configure logging levels in `application.properties`:
```properties
logging.level.ccapi.currencyconverter=DEBUG
logging.level.org.springframework.web=INFO
```

## Troubleshooting

### Common Issues

**403 Forbidden Error**
- Verify your API key is correct
- Check if API key is properly set in environment variables
- Ensure API key has the correct permissions

**Connection Timeout**
- Check your internet connection
- Verify swop.cx API is accessible
- Check firewall settings

**Validation Errors**
- Ensure amount is positive
- Currency codes should be valid ISO codes (USD, EUR, etc.)
