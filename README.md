# Spring Boot Rate Limiter

## Overview

This project implements a rate-limited API gateway middleware using Spring Boot and Redis.

Features:
- 100 requests per minute per authenticated user
- Redis-based request tracking
- HTTP 429 response on limit exceed
- JWT-style authentication flow
- Unit testing with Mockito

---

## Tech Stack

- Java 17
- Spring Boot
- Spring Security
- Redis
- Maven
- Mockito

---

## Design Decisions

### Why Redis?
Redis provides atomic increment operations and shared state across multiple instances.

### Why Filter-based implementation?
Rate limiting is middleware logic affecting all APIs, so filters centralize the implementation cleanly.

### Why Fixed Window?
A fixed-window approach is simple and efficient for current requirements.

### Thread Safety
Redis INCR operation is atomic, helping prevent race conditions during concurrent requests.

---

## Running Locally

### Start Redis

```bash 
brew services start redis 
```

## Architecture Flow

![Architecture](architecture-diagram.png)
