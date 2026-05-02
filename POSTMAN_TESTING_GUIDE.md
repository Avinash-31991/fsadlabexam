# Delivery Management API - Postman Testing Guide

## Application Setup
- **Base URL**: `http://localhost:8080`
- **Database**: H2 (in-memory) - fsadendexam
- **H2 Console**: `http://localhost:8080/h2-console`

## API Endpoints

### 1. Add Delivery (POST)
**Endpoint**: `POST http://localhost:8080/deliveries`

**Headers**:
```
Content-Type: application/json
```

**Request Body**:
```json
{
  "deliveryId": 1,
  "name": "Electronics Order",
  "date": "2026-05-02",
  "status": "In Transit",
  "location": "New York",
  "trackingNumber": "TRACK123456"
}
```

**Expected Response** (Status: 200 OK):
```json
{
  "deliveryId": 1,
  "name": "Electronics Order",
  "date": 1746273000000,
  "status": "In Transit",
  "location": "New York",
  "trackingNumber": "TRACK123456"
}
```

---

### 2. Get All Deliveries (GET)
**Endpoint**: `GET http://localhost:8080/deliveries`

**Response** (Status: 200 OK):
```json
[
  {
    "deliveryId": 1,
    "name": "Electronics Order",
    "date": 1746273000000,
    "status": "In Transit",
    "location": "New York",
    "trackingNumber": "TRACK123456"
  }
]
```

---

### 3. Get Delivery by ID (GET)
**Endpoint**: `GET http://localhost:8080/deliveries/1`

**Response** (Status: 200 OK):
```json
{
  "deliveryId": 1,
  "name": "Electronics Order",
  "date": 1746273000000,
  "status": "In Transit",
  "location": "New York",
  "trackingNumber": "TRACK123456"
}
```

---

### 4. Delete Delivery (DELETE)
**Endpoint**: `DELETE http://localhost:8080/deliveries/1`

**Response** (Status: 200 OK):
```
Delivery Deleted Successfully
```

---

## Testing Steps in Postman

1. **Add a Delivery** - POST request with the delivery details. Make sure to set a unique deliveryId (must be provided manually and not null).

2. **View All Deliveries** - GET request to see all stored deliveries.

3. **View Specific Delivery** - GET request with delivery ID to retrieve specific delivery.

4. **Delete a Delivery** - DELETE request with delivery ID to remove a delivery from the system.

---

## Important Notes

- **Delivery ID**: Must be manually provided in POST requests and cannot be null
- **Date Format**: Use YYYY-MM-DD format
- **Database**: Uses H2 in-memory database (data will be cleared when application restarts)
- **Status**: Can be "Pending", "In Transit", "Delivered", "Cancelled", etc.

---

## H2 Console Access

You can also view the database:
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:fsadendexam`
- Username: `root`
- Password: `1234`

Query example: `SELECT * FROM deliveries;`
