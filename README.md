# Docker Orchestration – Spring Boot (Kafka + MySQL)

A containerized microservices system demonstrating asynchronous communication using **Apache Kafka**, **Spring Boot**, and **MySQL**, orchestrated via **Docker Compose**.

This project simulates an order processing pipeline:

* A **Producer service** publishes order events to Kafka
* A **Consumer service** consumes events and persists them to a database
* Infrastructure (Kafka, ZooKeeper, MySQL) is fully containerized

---

## Architecture Overview

```
Client → Producer API → Kafka Topic → Consumer Service → MySQL
```

### Components

| Service       | Description                                                    |
| ------------- | -------------------------------------------------------------- |
| **Producer**  | REST API that publishes `Order` messages to Kafka              |
| **Consumer**  | Kafka listener that consumes messages and stores them in MySQL |
| **Kafka**     | Message broker for asynchronous communication                  |
| **ZooKeeper** | Kafka dependency for broker coordination                       |
| **MySQL**     | Persistent storage for processed orders                        |

---

## Tech Stack

* **Java 17**
* **Spring Boot**
* **Spring Kafka**
* **Spring Data JPA**
* **MySQL 8**
* **Apache Kafka**
* **Docker & Docker Compose**
* **Lombok**

---

## Project Structure

```
docker-orchestration-spring-boot/
│
├── producer/          # Kafka producer service
├── consumer/          # Kafka consumer service
├── pssdata/           # Shared DTOs (Order, Item)
├── docker-compose.yml
├── .env.example
└── README.md
```

---

## Kafka Flow

### Producer

* Endpoint: `POST /api/v1/kafka/publish`
* Publishes `Order` JSON to topic: `pss_order`

### Consumer

* Listens to: `pss_order`
* Persists to: `orders` table (MySQL)

---

## API Endpoints

### Producer

```http
POST /api/v1/kafka/publish
Content-Type: application/json
```

Example payload:

```json
{
  "id": 1,
  "customerName": "John Doe",
  "product": "Laptop",
  "quantity": 2
}
```

---

### Consumer

```http
GET /api/orders
```

Returns all persisted orders.

---

## Running the Project (Docker)

### 1. Create `.env` file

Copy from example:

```bash
cp .env.example .env
```

Example values:

```
MYSQL_ROOT_PASSWORD=root
MYSQL_ROOT_USER=root

MYSQL_DATABASE=pss_db
PRODUCER_DB_NAME=producer_db
CONSUMER_DB_NAME=consumer_db
```

---

### 2. Build Docker Images

From root directory:

```bash
docker build -t pss-producer ./producer
docker build -t pss-consumer ./consumer
```

---

### 3. Run Services

```bash
docker-compose up -d
```

---

### 4. Verify

* Producer API: http://localhost:9080
* Consumer API: http://localhost:8080
* MySQL: localhost:3306

---

## Docker Compose Notes

* Kafka uses **internal DNS (`kafka:9092`)**
* MySQL uses **health checks** to ensure readiness before services start
* Services communicate via a shared Docker network (`pss-network`)

---

## Improvements / TODO

* [ ] Add `Dockerfile` for `pssdata` or convert to shared Maven module
* [ ] Add `.dockerignore` for optimized builds
* [ ] Add schema migration (Flyway / Liquibase)
* [ ] Add retry & dead-letter queue for Kafka
* [ ] Add API validation and exception handling
* [ ] Add monitoring (Prometheus / Grafana)

---

## Key Concepts Demonstrated

* Event-driven architecture
* Asynchronous messaging (Kafka)
* Microservice communication
* Container orchestration with Docker Compose
* Database persistence with JPA

