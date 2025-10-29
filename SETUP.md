# Online Fee Payment and Receipt Management System - Setup Guide

## Quick Start

1. **Prerequisites**
   - Java 8 or higher
   - Maven 3.6+

2. **Run the Application**
   ```bash
   mvn spring-boot:run
   ```

3. **Access the Application**
   - Open browser: `http://localhost:9090`
   - No login required - direct portal access

## Application Features

### Student Portal (`/student`)
- View fee structure
- Pay fees online (simulation)
- Download receipts
- Payment history

### Admin Portal (`/admin`)
- Dashboard with statistics
- Manage fee categories
- View reports and analytics
- Export data

## Technology Stack
- **Backend**: Java 8, Spring Boot 2.5.14
- **Frontend**: Thymeleaf, Bootstrap 5, Chart.js
- **Build**: Maven

## Project Structure
```
src/
├── main/
│   ├── java/com/feepayment/
│   │   ├── controller/WebController.java
│   │   └── FeePaymentApplication.java
│   └── resources/
│       ├── templates/
│       │   ├── dashboard.html
│       │   ├── admin/dashboard.html
│       │   └── student/fees.html
│       └── application.properties
└── pom.xml
```

## Key URLs
- `/` - Main dashboard
- `/student` - Student portal
- `/admin` - Admin portal
- `/student/fees` - Fee payment interface
- `/admin/dashboard` - Admin management

## Notes
- Application runs on port 9090
- No authentication required
- Payment simulation with 80% success rate
- Modern glassmorphism UI design