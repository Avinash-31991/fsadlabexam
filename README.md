# FSAD Lab Exam Spring Boot Application

This is a Spring Boot + JPA application for the `Order` entity.

## Structure
- `src/main/java/com/klef/fsad/exam/model/Order.java`
- `src/main/java/com/klef/fsad/exam/repository/OrderRepository.java`
- `src/main/java/com/klef/fsad/exam/service/OrderService.java`
- `src/main/java/com/klef/fsad/exam/controller/OrderController.java`
- `src/main/resources/application.properties`

## Run
1. Install Maven: `sudo apt install maven`
2. Build: `mvn clean package`
3. Run: `mvn spring-boot:run`

## Endpoints
- `POST http://localhost:8080/orders`
- `GET http://localhost:8080/orders`

## Example JSON
```json
{
  "orderId": 1,
  "name": "Laptop",
  "date": "2026-05-02",
  "status": "Delivered"
}
```

## Notes
- `orderId` is manually provided.
- Uses H2 in-memory database.
- `spring.jpa.hibernate.ddl-auto=update` ensures the schema is created automatically.
