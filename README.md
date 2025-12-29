# Carbon Footprint API

## 👨‍💻 Author
Piyush Wamanrao Gedam

## 📌 Project Overview
The Carbon Footprint API is a Spring Boot based RESTful web service that calculates the estimated carbon footprint generated during the shipping of a product. It uses predefined CO₂ emission factors for different transport modes to provide an approximate environmental impact.

---

## ❓ Problem Statement
E-commerce platforms often do not provide users with information about the environmental impact of product shipping. This project aims to estimate CO₂ emissions based on distance, weight, and transport mode, helping users become more environmentally aware.

---

## 🛠️ Tech Stack
- Java 11
- Spring Boot
- Gradle
- REST APIs
- Postman (for testing)

---

## ⚙️ How It Works
1. The client sends shipping details (distance, weight, transport mode) in JSON format.
2. The backend validates the input.
3. The service layer calculates the carbon footprint using emission factor datasets.
4. The API returns the calculated CO₂ emission in kilograms.

---

## 🚀 API Endpoint

### Calculate Carbon Footprint
- **URL:** `/api/calculate-carbon`
- **Method:** `POST`
- **Content-Type:** `application/json`


---

## 🔌 E-commerce Plugin Integration

This API is designed to work as a plugin for e-commerce platforms. During the checkout process, the e-commerce backend can call this API by sending shipment details such as distance, weight, and transport mode.

The API responds with an estimated carbon footprint, which can be displayed to users to promote environmental awareness.

This loose coupling allows easy integration with any e-commerce system without modifying its core logic.


#### Request Body
```json
{
  "distance": 500,
  "weight": 2,
  "transportMode": "road"
}


