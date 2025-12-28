# Trainer Attendance Tracking System

A comprehensive Spring Boot application for managing trainer attendance with REST APIs, database integration, and professional logging.

## Features

- **Employee Management**: CRUD operations for trainer/employee records
- **Attendance Logging**: Track check-in/check-out times
- **Daily Summaries**: Generate attendance reports with pagination
- **Admin Management**: Secure admin user management with password encryption
- **Professional Logging**: Comprehensive logging throughout the application
- **Security**: Password encryption using BCrypt
- **Database**: H2 in-memory database for development, MySQL support for production

## Technology Stack

- **Framework**: Spring Boot 3.4.12
- **Database**: H2 (development), MySQL (production)
- **Security**: Spring Security with BCrypt password encoding
- **ORM**: JPA/Hibernate
- **Build Tool**: Maven
- **Java Version**: 17

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Running the Application

1. Clone the repository
2. Navigate to the project directory
3. Run the application:

```bash
cd springapp
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`

### Database Access

- **H2 Console**: `http://localhost:8080/h2-console`
- **JDBC URL**: `jdbc:h2:mem:testdb`
- **Username**: `sa`
- **Password**: (empty)

## API Endpoints

### Employee Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/employees` | Get all employees |
| GET | `/employees/{id}` | Get employee by ID |
| POST | `/employees` | Create new employee |
| PUT | `/employees/{id}` | Update employee |

**Employee JSON Example:**
```json
{
  "empCode": "EMP001",
  "name": "John Doe",
  "email": "john.doe@example.com",
  "department": "Training"
}
```

### Attendance Logs

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/attendancelogs` | Get all attendance logs |
| GET | `/attendancelogs/{id}` | Get attendance log by ID |
| POST | `/attendancelogs` | Create attendance log |
| PUT | `/attendancelogs/{id}` | Update attendance log |

**Attendance Log JSON Example:**
```json
{
  "employeeCode": "EMP001",
  "date": "2024-01-15",
  "checkInTime": "09:00:00",
  "checkOutTime": "17:00:00"
}
```

### Daily Attendance Summary

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/daily-summary/create` | Create daily summary |
| GET | `/daily-summary/employee/{id}?page=0&size=10` | Get summaries by employee ID |
| GET | `/daily-summary/employee/code/{empCode}?startDate=2024-01-01&endDate=2024-01-31&page=0&size=10` | Get summaries by employee code and date range |

### Admin Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/admin` | Get all admin users |
| GET | `/admin/{id}` | Get admin user by ID |
| POST | `/admin/create` | Create admin user |
| PUT | `/admin/{id}` | Update admin user |

**Admin User JSON Example:**
```json
{
  "username": "admin",
  "password": "securepassword",
  "email": "admin@example.com"
}
```

### Attendance Records

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/attendance-records` | Get all attendance records |
| GET | `/attendance-records/{id}` | Get attendance record by ID |
| POST | `/attendance-records` | Create attendance record |

## Testing

Run all tests:
```bash
./mvnw test
```

The application includes 62 comprehensive test cases covering:
- Directory structure validation
- Model annotations and relationships
- Repository functionality
- Controller endpoints
- Service layer logic
- Pagination features
- Exception handling

## Security Features

- **Password Encryption**: All admin passwords are encrypted using BCrypt
- **Input Validation**: Comprehensive validation on all input fields
- **Security Configuration**: Basic security setup with permissive access for development

## Logging

The application uses SLF4J with Logback for comprehensive logging:
- **INFO level**: Important business operations
- **DEBUG level**: Detailed service operations
- **WARN level**: Warning conditions
- **ERROR level**: Error conditions

## Database Schema

The application creates the following tables:
- `employees` - Employee/trainer information
- `attendance_logs` - Daily attendance logs
- `attendance_records` - Attendance status records
- `daily_attendance_summary` - Aggregated daily summaries
- `admin_users` - System administrators
- `attendance_log_status` - Status reference data

## Production Configuration

For production deployment, update `application.properties`:

```properties
# MySQL Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/attendance_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=validate
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Ensure all tests pass
6. Submit a pull request

## License

This project is developed for educational purposes.