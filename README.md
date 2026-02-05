# Items REST API

This is a simple Spring Boot REST API project that manages items using in-memory storage (ArrayList).

---

## How to Run

1. Open terminal inside project folder

2. Run:

mvn spring-boot:run

3. App runs on:

http://localhost:8080

---

## API Endpoints

### Add Item

POST /items

Request Body:

{
  "name": "Laptop",
  "description": "Dell"
}

---

### Get All Items

GET /items

---

### Get Item by ID

GET /items/1

---

## Validation

Name field is mandatory.
Description field is mandatory.

---

## Important Notes

- Data stored in ArrayList
- ID auto-generated
- Data resets on restart

---

## Deployment

Application deployed on Render.
