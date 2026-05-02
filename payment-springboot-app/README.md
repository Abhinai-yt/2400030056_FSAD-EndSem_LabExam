# Payment Spring Boot Application

A Spring Boot RESTful API application for managing Payment entities using JPA and MySQL database.

## Project Details

- **Package**: `com.klef.fsad.exam`
- **Database**: `fsadendexam`
- **Entity**: Payment
- **Framework**: Spring Boot 2.7.14
- **Build Tool**: Maven
- **Java Version**: 11

## Project Structure

```
payment-springboot-app/
├── pom.xml
├── README.md
├── Postman_Collection.json
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── klef/
        │           └── fsad/
        │               └── exam/
        │                   ├── PaymentApplication.java       (Main Class)
        │                   ├── model/
        │                   │   └── Payment.java              (Entity)
        │                   ├── repository/
        │                   │   └── PaymentRepository.java    (JPA Repository)
        │                   ├── service/
        │                   │   └── PaymentService.java       (Service Layer)
        │                   └── controller/
        │                       └── PaymentController.java    (REST Controller)
        └── resources/
            └── application.properties                       (Configuration)
```

## Payment Entity

The Payment entity includes the following properties:

- **Payment ID**: Manually provided (Primary Key, NOT NULL)
- **Name**: Payment name (String)
- **Date**: Payment date (java.util.Date)
- **Status**: Payment status (String)
- **Amount**: Payment amount (Double)
- **Payment Method**: Method of payment (String)
- **Description**: Payment description (String)

## API Endpoints

### 1. POST Operations

#### Add Payment
- **URL**: `http://localhost:8080/api/payments/add`
- **Method**: POST
- **Headers**: `Content-Type: application/json`
- **Request Body**:
```json
{
    "paymentId": 1001,
    "name": "John Doe",
    "date": "2024-05-02",
    "status": "Completed",
    "amount": 5000.00,
    "paymentMethod": "Credit Card",
    "description": "Monthly subscription payment"
}
```

### 2. GET Operations

#### Get All Payments
- **URL**: `http://localhost:8080/api/payments/all`
- **Method**: GET

#### Get Payment by ID
- **URL**: `http://localhost:8080/api/payments/{id}`
- **Method**: GET
- **Example**: `http://localhost:8080/api/payments/1001`

#### Get Payments by Status
- **URL**: `http://localhost:8080/api/payments/status/{status}`
- **Method**: GET
- **Example**: `http://localhost:8080/api/payments/status/Completed`

#### Get Payments by Name
- **URL**: `http://localhost:8080/api/payments/name/{name}`
- **Method**: GET
- **Example**: `http://localhost:8080/api/payments/name/John%20Doe`

### Additional Operations

#### Update Payment
- **URL**: `http://localhost:8080/api/payments/update/{id}`
- **Method**: PUT
- **Headers**: `Content-Type: application/json`

#### Delete Payment
- **URL**: `http://localhost:8080/api/payments/delete/{id}`
- **Method**: DELETE

## Prerequisites

- Java JDK 11 or higher
- Maven 3.6 or higher
- MySQL 8.0 or higher
- Postman (for API testing)
- MySQL server running on localhost:3306

## Database Setup

1. **Create the database**:
```sql
CREATE DATABASE fsadendexam;
```

2. **Update database credentials** in `application.properties` if needed:
```properties
spring.datasource.username=root
spring.datasource.password=root
```

3. The table will be **automatically created** by Hibernate when the application starts.

## How to Build and Run

### 1. Build the project
```bash
mvn clean install
```

### 2. Run the application
```bash
mvn spring-boot:run
```

Or run the JAR file:
```bash
java -jar target/payment-springboot-app-1.0.0.jar
```

### 3. Verify the application is running
Open browser and navigate to:
```
http://localhost:8080/api/payments/all
```

## Testing with Postman

### Step 1: Import Postman Collection
- Open Postman
- Click on "Import" button
- Select the `Postman_Collection.json` file from the project directory
- The collection will be imported with all pre-configured requests

### Step 2: Test POST Operation (Add Payment)

1. **Select Request**: Choose "Add Payment" from the imported collection
2. **Verify URL**: `http://localhost:8080/api/payments/add`
3. **Set Method**: POST
4. **Set Headers**:
   - Key: `Content-Type`
   - Value: `application/json`
5. **Set Body** (select raw JSON):
```json
{
    "paymentId": 1001,
    "name": "Alice Johnson",
    "date": "2024-05-02",
    "status": "Completed",
    "amount": 10000.00,
    "paymentMethod": "Debit Card",
    "description": "Product purchase"
}
```
6. **Click Send**
7. **Expected Response**: Status 201 Created with payment details

### Step 3: Test GET Operations

#### Test 1: Get All Payments
1. **Select Request**: "Get All Payments"
2. **URL**: `http://localhost:8080/api/payments/all`
3. **Method**: GET
4. **Click Send**
5. **Expected Response**: Status 200 OK with array of all payments

#### Test 2: Get Payment by ID
1. **Select Request**: "Get Payment by ID"
2. **URL**: `http://localhost:8080/api/payments/1001`
3. **Method**: GET
4. **Click Send**
5. **Expected Response**: Status 200 OK with payment details

#### Test 3: Get Payments by Status
1. **Select Request**: "Get Payments by Status"
2. **URL**: `http://localhost:8080/api/payments/status/Completed`
3. **Method**: GET
4. **Click Send**
5. **Expected Response**: Status 200 OK with filtered payments

### Sample Test Data

Add these payments for testing:

**Payment 1:**
```json
{
    "paymentId": 1001,
    "name": "Alice Johnson",
    "date": "2024-05-02",
    "status": "Completed",
    "amount": 10000.00,
    "paymentMethod": "Debit Card",
    "description": "Product purchase"
}
```

**Payment 2:**
```json
{
    "paymentId": 1002,
    "name": "Bob Smith",
    "date": "2024-05-01",
    "status": "Pending",
    "amount": 5000.00,
    "paymentMethod": "UPI",
    "description": "Service payment"
}
```

**Payment 3:**
```json
{
    "paymentId": 1003,
    "name": "Charlie Brown",
    "date": "2024-04-30",
    "status": "Failed",
    "amount": 2500.00,
    "paymentMethod": "Net Banking",
    "description": "Refund processing"
}
```

## Important Notes

- **Payment ID is MANDATORY** and must be provided manually (not auto-generated)
- Payment ID must not be null, otherwise the API will return a 400 Bad Request error
- The database schema is automatically created/updated by Hibernate
- SQL queries are logged to console for debugging
- Date format: `yyyy-MM-dd`
- Make sure MySQL service is running before starting the application

## Configuration Files

### application.properties
- Database: `fsadendexam`
- Port: `8080`
- JPA: `hibernate.ddl-auto=update`
- SQL logging: enabled

### pom.xml
- Spring Boot: 2.7.14
- MySQL Connector: 8.0.33
- Spring Data JPA
- Spring Web
- Validation API

## Troubleshooting

1. **Database Connection Error**: Verify MySQL is running and credentials are correct
2. **Port Already in Use**: Change the port in `application.properties`
3. **Payment ID Null Error**: Ensure paymentId is provided in the request body
4. **404 Not Found**: Verify the URL and endpoint mapping

## API Response Codes

- `200 OK`: Successful GET request
- `201 Created`: Successful POST request
- `400 Bad Request`: Invalid request (e.g., null Payment ID)
- `404 Not Found`: Resource not found
- `500 Internal Server Error`: Server error

## Author

FSAD End Exam Project - com.klef.fsad.exam package
