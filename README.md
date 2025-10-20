# 🧭 Spring Boot Kafka Ordering Service 

A complete **Spring Boot 3.5.6 + Apache Kafka (Confluent 7.6.0)** example demonstrating **Producer and Consumer microservices** communicating via Kafka topics using **Docker Compose**.

---

## 🚀 Features

* Docker-based single-node Kafka setup.
* Separate **Producer** and **Consumer** Spring Boot applications.
* Three Kafka topics for different stages of order processing.
* REST endpoints for producing Kafka messages.
* Auto-created topics using Spring Kafka `TopicBuilder`.
* Line-by-line annotated Java classes (in Notion doc version).

---

## 🧰 Technologies Used

* **Spring Boot 3.5.6**
* **Spring Kafka**
* **Apache Kafka 7.6.0 (Confluent)**
* **Docker Compose**
* **Java 17**

---

## 🧱 Architecture Overview

```
Producer → Kafka Broker → Consumer
```

### Topics Used

| Topic                      | Purpose                               |
| -------------------------- | ------------------------------------- |
| `new_orders_topic`         | For new order creation events         |
| `processing_updates_topic` | For order status updates              |
| `shipped_orders_topic`     | For shipment completion notifications |

---

## ⚙️ Setup Instructions

### 1️⃣ Start Kafka using Docker Compose

```bash
docker compose up -d
```

This starts a Kafka broker on port **9092**.

### 2️⃣ Start Producer Service

```bash
cd producer
mvn spring-boot:run
```

Server runs on **port 9984**.

### 3️⃣ Start Consumer Service

```bash
cd consumer
mvn spring-boot:run
```

Server runs on **port 9983**.

---

## 🔗 Producer Endpoints

| Method | Endpoint                                            | Description                 | Kafka Topic                |
| ------ | --------------------------------------------------- | --------------------------- | -------------------------- |
| POST   | `/api/events/publish-new-order/{orderId}/{product}` | Publishes new order event   | `new_orders_topic`         |
| POST   | `/api/events/publish-update/{orderId}/{status}`     | Publishes processing update | `processing_updates_topic` |
| POST   | `/api/events/publish-shipped/{orderId}/{carrier}`   | Publishes shipped event     | `shipped_orders_topic`     |

### Example:

```bash
curl -X POST http://localhost:9984/api/events/publish-new-order/101/laptop
curl -X POST http://localhost:9984/api/events/publish-update/101/processing
curl -X POST http://localhost:9984/api/events/publish-shipped/101/fedex
```

---

## 🎧 Consumer Behavior

Each topic listener automatically consumes messages and logs them to the console with different log levels.

| Listener           | Log Level | Example Log                                                              |
| ------------------ | --------- | ------------------------------------------------------------------------ |
| New Orders         | INFO      | `CONSUMED [New Orders]: New order received for product: laptop`          |
| Processing Updates | WARN      | `CONSUMED [Processing Updates]: Order 101 status updated to: processing` |
| Shipped Orders     | ERROR     | `CONSUMED [Shipped Orders]: Order 101 shipped via: fedex`                |

---

## 🗂️ Folder Structure

```
├── docker-compose.yml
├── producer
│   ├── src/main/java/com/yog/test/kafakaproducer
│   │   ├── controller/EventController.java
│   │   ├── service/KafkaProducerService.java
│   │   ├── config/KafkaTopicConfig.java
│   │   └── KafakaProducerApplication.java
│   └── resources/application.properties
│
└── consumer
    ├── src/main/java/com/yog/test/kafkaconsumerapplication
    │   ├── service/KafkaConsumerService.java
    │   └── KafkaConsumerApplication.java
    └── resources/application.properties
```

---

## 🧩 Example Flow

```mermaid
graph TD
A[REST API - Producer] -->|Publishes messages| B[Kafka Broker]
B -->|new_orders_topic| C[Consumer - New Orders]
B -->|processing_updates_topic| D[Consumer - Processing Updates]
B -->|shipped_orders_topic| E[Consumer - Shipped Orders]
```

---

## 💡 Future Enhancements

* Add **Schema Registry** (Avro / JSON Schema)
* Integrate **Kafka Connect** with databases
* Add **Retry Mechanisms and DLQ (Dead Letter Queue)**
* Secure topics using **SASL/SSL authentication**
* Introduce **Transactional Producers/Consumers**

---

## 🧠 Author

**Yog** — Spring Boot & Kafka Enthusiast.

📘 Full developer documentation (with detailed code comments) is available in LinkedIn https://www.linkedin.com/in/p-yoganarasimha-reddy-03bba7223/recent-activity/all/


