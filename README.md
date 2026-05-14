# Spring Boot Cache Demo

A simple project demonstrating how caching can improve API performance in Spring Boot applications.

This project uses Spring Boot local in-memory cache to reduce unnecessary processing and improve response times for frequently requested data.

The main objective is to demonstrate:

- How to implement caching in Spring Boot
- When caching is useful
- The difference between local cache and distributed cache
- Performance improvements using `@Cacheable`
- Basic architecture considerations for scalable applications

---

# Technologies

- Java 21
- Spring Boot 4
- Spring Cache
- Lombok
- Swagger / OpenAPI
- Maven

---

# Project Structure

```text
src
 └── main
     ├── java
     │   └── org.example.cache
     │       ├── controller
     │       ├── service
     │       ├── dto
     │       └── CacheDemoApplication.java
     └── resources
         └── application.yml
```

---

# How Caching Works

The first request simulates a slow external API call.

Subsequent requests return the cached response directly from memory.

Example:

```text
First request  -> ~2 seconds
Second request -> few milliseconds
```

---

# Example Endpoint

```http
GET /exchange-rates/USD
```

Example response:

```json
{
  "currency": "USD",
  "rate": 5.20,
  "timestamp": "2026-05-14T23:10:00"
}
```

---

# Cache Implementation

```java
@Cacheable(value = "exchangeRates", key = "#currency")
public ExchangeRateResponse getExchangeRate(String currency) {

    simulateSlowExternalApi();

    return ExchangeRateResponse.builder()
            .currency(currency)
            .rate(BigDecimal.valueOf(5.20))
            .timestamp(LocalDateTime.now())
            .build();
}
```

---

# Why Use Cache?

Caching is useful when:

- The same data is requested frequently
- External API calls are slow
- Database queries are expensive
- Data does not need real-time updates
- Performance becomes a bottleneck

Examples:

- Exchange rates
- Product catalogs
- Reports and dashboards
- User preferences
- Authentication tokens

---

# Local Cache vs Redis

This project uses local in-memory cache.

## Local Cache

Advantages:

- Simple implementation
- Very fast
- No additional infrastructure

Limitations:

- Cache is lost when the application restarts
- Each application instance has its own cache
- Not ideal for distributed environments

## Redis Cache

Distributed caching solutions like Redis are commonly used in:

- Cloud-native architectures
- Kubernetes environments
- Microservices ecosystems
- High-scale applications

Redis allows multiple application instances to share the same cache.

---

# Running the Project

## Clone repository

```bash
git clone https://github.com/YOUR_USERNAME/YOUR_REPOSITORY.git
```

## Run application

```bash
mvn spring-boot:run
```

---

# Swagger

Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

---

# Future Improvements

Possible next steps:

- Redis distributed cache
- Cache expiration (TTL)
- Docker Compose
- Metrics and observability
- Spring Boot Actuator
- Performance comparison using JMeter