# TODO - Online Fee Payment and Receipt Management System (MongoDB semester project)

- [ ] Replace SecurityConfig with real Spring Security authentication for student/admin (form login)
- [ ] Create models for Student/Admin/FeeCategory and update existing Mongo models accordingly
- [ ] Implement repositories for Student/Admin/FeeCategory/Payment/Receipt
- [ ] Implement services: AuthService, StudentService, AdminService, PaymentService, ReceiptService
- [ ] Implement controllers: StudentController, AdminController, PaymentController, ReceiptController
- [ ] Implement payment gateway UPI + Card demo with validation, transactionId generation, and receipt creation
- [ ] Implement fee-category CRUD for admin
- [ ] Update Thymeleaf templates to required routes:
  - /student/register, /student/login, /student/dashboard
  - /admin/register, /admin/login, /admin/dashboard
  - /student/payments, /student/receipt, /admin/fees, /admin/students, /admin/reports
- [ ] Ensure notifications/messages are correct for registration/login/payment
- [ ] Seed default fee categories if empty
- [ ] Seed default admin (admin@test.com/admin123) if absent
- [ ] Verify MongoDB collections in Compass
- [ ] Run commands: mvn clean install, mvn spring-boot:run

