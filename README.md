# 🚪 VStore - API Gateway Service

This is the **API Gateway** for the VStore microservices-based e-commerce platform. It serves as the single entry point for all client requests and is responsible for **routing** incoming requests to the appropriate downstream microservice (User, Product, etc.).

It discovers available services via the **Eureka Server**. This service is a core part of the [VStore project](https://github.com/your-username/VStore).

---

## ⚙️ Core Technologies

* **Framework**: Spring Boot
* **API Gateway**: Spring Cloud Gateway
* **Service Discovery**: Spring Cloud Eureka Client

---

## 🔑 Environment Variables

* **`PORT`**: `8999` (Default port for external requests)
* **`EUREKA_SERVER`**: The URL of the Eureka registry (e.g., `http://localhost:8761/eureka`)

---

## 🚀 API Routing

This service acts as a reverse proxy and does not expose its own business logic endpoints. It intelligently routes requests prefixed with paths like `/api/users`, `/api/products`, etc., to their respective microservices.

---

## ▶️ How to Run

1.  Ensure the **VStore-EurekaServer** is running.
2.  Navigate to the `VStore-GatewayService/` directory.
3.  Run the service using Maven:
    ```bash
    mvn spring-boot:run
    ```
4.  All API requests to the VStore platform should now be directed through:
    **[http://localhost:8999](http://localhost:8999)**
