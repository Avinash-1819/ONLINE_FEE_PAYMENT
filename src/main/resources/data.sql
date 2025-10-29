-- Insert sample users
INSERT INTO users (name, email, password, role) VALUES 
('Admin User', 'admin@test.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBaLyifVPoCBZu', 'admin'),
('John Doe', 'student1@test.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBaLyifVPoCBZu', 'student'),
('Jane Smith', 'student2@test.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBaLyifVPoCBZu', 'student'),
('Staff Member', 'staff@test.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBaLyifVPoCBZu', 'staff');

-- Insert sample fee structures
INSERT INTO fee_structure (category, amount, due_date) VALUES 
('Tuition Fee', 45000.00, '2024-03-31'),
('Library Fee', 5000.00, '2024-02-28'),
('Laboratory Fee', 8000.00, '2024-03-15'),
('Sports Fee', 2000.00, '2024-02-15'),
('Examination Fee', 3000.00, '2024-04-30');

-- Insert sample payments
INSERT INTO payments (user_id, amount, date, status, reference_no) VALUES 
(2, 45000.00, '2024-01-15 10:30:00', 'COMPLETED', 'PAY1705312200000'),
(2, 5000.00, '2024-01-20 14:45:00', 'COMPLETED', 'PAY1705744500000'),
(3, 45000.00, '2024-01-18 09:15:00', 'COMPLETED', 'PAY1705571700000'),
(3, 8000.00, '2024-01-25 16:20:00', 'PENDING', 'PAY1706198400000');

-- Insert sample receipts
INSERT INTO receipts (payment_id, receipt_no, issue_date, pdf_link) VALUES 
(1, 'RCP001', '2024-01-15 10:35:00', '/receipts/RCP001.pdf'),
(2, 'RCP002', '2024-01-20 14:50:00', '/receipts/RCP002.pdf'),
(3, 'RCP003', '2024-01-18 09:20:00', '/receipts/RCP003.pdf');