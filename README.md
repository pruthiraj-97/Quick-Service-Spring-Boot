# HomeSolutions - Quick-Service Home Services Platform

HomeSolutions is a robust, secure, and scalable RESTful API built with Spring Boot, designed to connect customers with skilled experts for on-demand home services. From plumbing to electrical work, HomeSolutions streamlines the entire process from booking to payment and support.

---

## 🚀 Key Features

- **Multi-Role Authentication**: Secure access for Admins, Customers, and Experts using JWT-based stateless authentication.
- **Service Catalog Management**: Comprehensive management of service categories, individual services, and optional add-ons.
- **Intelligent Booking System**: Seamless booking flow for customers to request services and for experts to manage their schedules.
- **Expert Matching**: Logic to assign or allow experts to pick up service requests based on availability and category.
- **Integrated Payments**: Secure payment processing for completed services.
- **Dynamic Pricing**: Support for various pricing models including base rates and add-on costs.
- **Rating & Review System**: Transparent feedback loop for service quality assurance.
- **Customer Support**: Integrated ticketing system for resolving issues and inquiries.
- **Admin Dashboard**: Centralized control for managing users, services, bookings, and platform health.

---

## 🛠️ Tech Stack

- **Framework**: Spring Boot 3.4.2
- **Language**: Java 17
- **Security**: Spring Security with JWT (JSON Web Tokens)
- **Database**: PostgreSQL
- **ORM**: Spring Data JPA / Hibernate
- **API Documentation**: Springdoc OpenAPI (Swagger UI)
- **Utilities**: Lombok, Jackson, JJWT
- **Testing**: JUnit 5, Mockito

---

## 📂 Project Structure

```text
src/main/java/com/hashedin/huspark/
├── config/        # Application configurations (Swagger, etc.)
├── constants/     # Global constants and enums
├── controller/    # REST API endpoints
├── dto/           # Data Transfer Objects
├── exceptions/    # Global exception handling
├── model/         # Database entities
├── repository/    # Spring Data JPA repositories
├── security/      # JWT and Security filters
├── service/       # Business logic implementation
└── utils/         # Helper functions and utilities
```

---

## 🏁 Getting Started

### Prerequisites
- JDK 17 or higher
- Maven 3.6+
- PostgreSQL 14+

### Installation & Setup

1. **Clone the repository**:
   ```bash
   git clone <repository-url>
   cd homesolutions
   ```

2. **Database Setup**:
   Create a PostgreSQL database:
   ```sql
   CREATE DATABASE homesolutions;
   CREATE DATABASE homesolutions_test; -- For testing
   ```

3. **Configure Environment**:
   Update `src/main/resources/application.properties` with your credentials:
   ```properties
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

4. **Build and Run**:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

### API Documentation
Once the application starts, access the interactive Swagger UI at:
👉 [http://localhost:8000/swagger-ui.html](http://localhost:8000/swagger-ui.html)

---

## ⚡ API Endpoints Summary

| Module | Endpoint | Description | Access |
| :--- | :--- | :--- | :--- |
| **Auth** | `POST /auth/register` | Register Customer/Expert | Public |
| **Auth** | `POST /auth/login` | Login and get JWT | Public |
| **Admin** | `POST /auth/admin/register` | Register new Admin | Public/Internal |
| **Service** | `GET /services` | List all services | Public |
| **Booking** | `POST /bookings` | Create a service booking | Customer |
| **Expert** | `GET /experts/available` | Get available experts | Admin/Customer |
| **Payment** | `POST /payments/process` | Pay for a booking | Customer |
| **Support** | `POST /support/tickets` | Create a support ticket | Customer/Expert |

---

## 🧪 Testing

Run the test suite using Maven:
```bash
mvn test
```
The project uses JUnit 5 and Mockito for unit and integration testing.

---

## 🤝 Contributing

1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 📄 License
Distributed under the MIT License. See `LICENSE` for more information.
