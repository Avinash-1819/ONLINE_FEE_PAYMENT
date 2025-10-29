CREATE TABLE users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100),
  email VARCHAR(100) UNIQUE,
  password VARCHAR(255),
  role VARCHAR(50)
);

CREATE TABLE fee_structure (
  id INT AUTO_INCREMENT PRIMARY KEY,
  category VARCHAR(100),
  amount DECIMAL(10,2),
  due_date DATE
);

CREATE TABLE payments (
  id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT,
  amount DECIMAL(10,2),
  date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  status VARCHAR(50),
  reference_no VARCHAR(100),
  FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE receipts (
  id INT AUTO_INCREMENT PRIMARY KEY,
  payment_id INT,
  receipt_no VARCHAR(100),
  issue_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  pdf_link VARCHAR(255),
  FOREIGN KEY (payment_id) REFERENCES payments(id)
);