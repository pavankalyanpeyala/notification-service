# 📬 Notification Service

A Spring Boot REST API for managing users, notification preferences, and notification history.

---

## 🛠️ Tech Stack

- Java 17
- Spring Boot 3.2.5
- Spring Data JPA
- MySQL Database
- Hibernate ORM
- Lombok
- Maven

---

## ⚙️ Setup & Installation

### Prerequisites
- Java 17 installed
- MySQL installed and running
- Maven installed
- Postman (for testing)

### Steps to Run

1. **Clone or download** the project

2. **Configure database** in `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ems_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=yourpassword
```

3. **Build the project**
```bash
mvn clean install
```

4. **Run the application**
```bash
mvn spring-boot:run
```

5. **App will start on:**
```
http://localhost:8080
```

---

## 📁 Project Structure

```
notification-service/
├── src/main/java/com/example/notification/
│   ├── controller/
│   │   ├── UserController.java
│   │   ├── NotificationController.java
│   │   └── PreferenceController.java
│   ├── entity/
│   │   ├── User.java
│   │   ├── NotificationHistory.java
│   │   └── NotificationPreference.java
│   ├── repository/
│   │   ├── UserRepository.java
│   │   ├── NotificationRepository.java
│   │   └── PreferenceRepository.java
│   ├── service/
│   │   ├── UserService.java
│   │   ├── NotificationService.java
│   │   └── PreferenceService.java
│   ├── dto/
│   │   └── NotificationRequest.java
│   └── NotificationServiceApplication.java
├── src/main/resources/
│   └── application.properties
└── pom.xml
```

---

## 🗄️ Database Tables

| Table | Description |
|-------|-------------|
| `users` | Stores user info (name, email, phone) |
| `notification_preference` | Stores user notification preferences |
| `notification_history` | Stores all sent notifications |

---

## 📡 API Endpoints

### 👤 Users

| Method | URL | Description |
|--------|-----|-------------|
| POST | `/users` | Create a new user |
| GET | `/users` | Get all users |
| GET | `/users/{id}` | Get user by ID |

**Create User — Request Body:**
```json
{
  "name": "Kalyan",
  "email": "kalyan@example.com",
  "phone": "9346426115"
}
```

---

### ⚙️ Notification Preferences

| Method | URL | Description |
|--------|-----|-------------|
| PUT | `/preferences/{userId}` | Update preferences for a user |
| GET | `/preferences/{userId}` | Get preferences for a user |

**Update Preferences — Request Body:**
```json
{
  "emailEnabled": true,
  "smsEnabled": false,
  "pushEnabled": true
}
```

---

### 🔔 Notifications

| Method | URL | Description |
|--------|-----|-------------|
| POST | `/notifications/send` | Send a notification |
| GET | `/notifications/user/{userId}` | Get notifications by user |
| GET | `/notifications/status/{status}` | Get notifications by status |
| GET | `/notifications/type/{type}` | Get notifications by type |

**Send Notification — Request Body:**
```json
{
  "userId": 1,
  "type": "EMAIL",
  "message": "Your order has been placed."
}
```

**Notification Types:** `EMAIL`, `SMS`, `PUSH`

**Notification Status:** `SENT`, `FAILED`, `PENDING`

---

## 🧪 Testing with Postman

Test in this order:

1. `POST /users` — Create a user first
2. `PUT /preferences/1` — Set notification preferences
3. `POST /notifications/send` — Send a notification
4. `GET /notifications/user/1` — Verify notification was saved

> **Note:** For all POST/PUT requests set `Content-Type: application/json` in Headers and use `raw → JSON` in Body.

---

## 📝 application.properties

```properties
spring.application.name=notification-service
server.port=8080

spring.datasource.url=jdbc:mysql://localhost:3306/ems_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.open-in-view=false
```

---

## 👨‍💻 Author

Developed by **Peyala Pavan Kalyan**

---
