[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/fmp526gn)
[![Open in Visual Studio Code](https://classroom.github.com/assets/open-in-vscode-2e0aaae1b6195c2367325f4f02e2d04e9abb55f0b24a779b69b11b9e10269abc.svg)](https://classroom.github.com/online_ide?assignment_repo_id=21355768&assignment_repo_type=AssignmentRepo)

# Online Fee Payment and Receipt Management System

A comprehensive Java web application for managing student fee payments and generating digital receipts with a modern, animated UI.

## 🚀 Features

### Core Functionality
- **Role-based Authentication**: Students, Staff, and Admin access levels
- **Fee Management**: Admin can create and manage fee categories
- **Online Payments**: Mock payment gateway with success/failure simulation
- **Receipt Generation**: Automatic digital receipt generation
- **Transaction Tracking**: Complete payment history and audit trails
- **Reports & Analytics**: Comprehensive charts and export functionality

### UI Features
- **Modern Design**: Glassmorphism cards with gradient backgrounds
- **Animations**: Smooth fade-in, slide-in, and hover effects
- **Responsive**: Mobile-friendly Bootstrap 5 design
- **Interactive Charts**: Chart.js integration for data visualization
- **Real-time Validation**: Form validation with instant feedback

## 🛠 Technology Stack

- **Backend**: Java 24, Spring Boot 3.3+
- **Frontend**: Thymeleaf, Bootstrap 5, Chart.js
- **Database**: MySQL 8.0
- **Security**: Spring Security with BCrypt
- **Build Tool**: Maven

## 📋 Prerequisites

- Java 24 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher

## 🗄️ Database Setup

1. **Create MySQL database:**
```sql
CREATE DATABASE online_feepayment;
```

2. **Update database credentials in `application.yml`:**
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/online_feepayment
    username: root
    password: root
```

## 🚀 Running the Application

1. **Clone the repository**
```bash
git clone <repository-url>
cd online-fee-payment-system
```

2. **Build the application**
```bash
mvn clean install
```

3. **Run the application**
```bash
mvn spring-boot:run
```

4. **Access the application**
   - Open your browser and go to `http://localhost:8085`

## 👥 Default Login Credentials

The application comes with pre-configured demo accounts:

| Role | Email | Password |
|------|-------|----------|
| Admin | admin@test.com | admin123 |
| Student 1 | student1@test.com | password |
| Student 2 | student2@test.com | password |
| Staff | staff@test.com | password |

## 📱 Application Features

### For Students:
- View fee structure and due dates
- Make online payments with mock gateway
- Download payment receipts
- View payment history
- Track pending fees

### For Administrators:
- Manage fee categories (CRUD operations)
- View comprehensive reports and analytics
- Monitor payment trends with charts
- Export data to CSV/PDF
- Track student payment status

### For Staff:
- View student information
- Assist with payment queries
- Access basic reports

## 🎨 UI Components

### Design Elements:
- **Glassmorphism Cards**: Semi-transparent cards with blur effects
- **Gradient Backgrounds**: Beautiful color transitions
- **Animated Statistics**: Counters with smooth animations
- **Interactive Tables**: Sortable, searchable, and paginated
- **Toast Notifications**: Real-time feedback messages
- **Modal Dialogs**: Clean popup forms and confirmations

### Color Scheme:
- Primary: `#4e54c8` (Purple Blue)
- Secondary: `#8f94fb` (Light Purple)
- Accent: `#00c9a7` (Teal)
- Success: `#28a745` (Green)
- Warning: `#ffc107` (Yellow)
- Danger: `#dc3545` (Red)

## 📊 Charts & Analytics

The application includes several interactive charts:
- **Payment Trends**: Line chart showing monthly collections
- **Fee Categories**: Pie chart of fee distribution
- **Payment Status**: Doughnut chart of payment statuses
- **Daily Collections**: Bar chart of daily trends

## 🔧 API Endpoints

### Authentication
- `POST /login` - User login
- `POST /api/register` - User registration
- `GET /logout` - User logout

### Student APIs
- `GET /student/fees` - View student fees
- `GET /student/payments` - View payment history
- `POST /student/api/payment/initiate` - Initiate payment
- `POST /student/api/payment/complete` - Complete payment

### Admin APIs
- `GET /admin/fees` - Manage fee categories
- `POST /admin/api/fees` - Create new fee category
- `PUT /admin/api/fees/{id}` - Update fee category
- `DELETE /admin/api/fees/{id}` - Delete fee category
- `GET /admin/reports` - View payment reports

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/feepayment/
│   │   ├── controller/          # REST controllers
│   │   │   ├── MainController.java
│   │   │   ├── StudentController.java
│   │   │   └── AdminController.java
│   │   ├── service/             # Business logic
│   │   │   ├── UserService.java
│   │   │   ├── PaymentService.java
│   │   │   └── FeeService.java
│   │   ├── repository/          # Data access layer
│   │   │   ├── UserRepository.java
│   │   │   ├── PaymentRepository.java
│   │   │   ├── FeeStructureRepository.java
│   │   │   └── ReceiptRepository.java
│   │   ├── model/               # Entity models
│   │   │   ├── User.java
│   │   │   ├── Payment.java
│   │   │   ├── FeeStructure.java
│   │   │   └── Receipt.java
│   │   ├── config/              # Configuration
│   │   │   └── SecurityConfig.java
│   │   └── FeePaymentApplication.java
│   └── resources/
│       ├── templates/           # Thymeleaf templates
│       │   ├── login.html
│       │   ├── dashboard.html
│       │   ├── student/
│       │   │   └── fees.html
│       │   └── admin/
│       │       ├── fees.html
│       │       └── reports.html
│       ├── static/              # CSS, JS files
│       │   ├── css/style.css
│       │   └── js/app.js
│       ├── application.yml      # Configuration
│       ├── schema.sql          # Database schema
│       └── data.sql            # Initial data
└── test/                       # Unit tests
```

## 🎯 Key Features Implementation

### Payment Processing
- Mock payment gateway with 80% success rate
- Real-time payment status updates
- Automatic receipt generation
- Transaction reference number generation

### Security
- BCrypt password encoding
- Session-based authentication
- Role-based access control
- CSRF protection disabled for API endpoints

### UI/UX Enhancements
- Smooth animations and transitions
- Loading spinners for async operations
- Form validation with real-time feedback
- Responsive design for all screen sizes
- Toast notifications for user feedback

### Data Management
- JPA/Hibernate for database operations
- Automatic schema creation and data initialization
- Comprehensive CRUD operations
- Data export functionality (CSV/PDF)

## 🔮 Future Enhancements

- Email notifications for payment confirmations
- Integration with real payment gateways (Stripe, Razorpay)
- Advanced reporting with more chart types
- Mobile app development
- Bulk payment processing
- Fee reminder notifications
- Multi-language support
- Dark mode toggle

## 🐛 Troubleshooting

### Common Issues:

1. **Database Connection Error**
   - Ensure MySQL is running
   - Check database credentials in `application.yml`
   - Verify database `online_feepayment` exists

2. **Port Already in Use**
   - Change port in `application.yml`: `server.port: 8086`
   - Or kill the process using port 8085

3. **Java Version Issues**
   - Ensure Java 24 is installed and configured
   - Check `JAVA_HOME` environment variable

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📞 Support

For support and queries, please contact the development team or create an issue in the repository.

---

**Built with ❤️ using Java 24, Spring Boot, and modern web technologies**