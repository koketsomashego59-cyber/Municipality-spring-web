-- Database setup script for Municipality System (MySQL 8+)
CREATE DATABASE IF NOT EXISTS municipalsystem;
USE municipalsystem;

CREATE TABLE IF NOT EXISTS residents (
    request_id INT AUTO_INCREMENT PRIMARY KEY,
    citizen_first_name VARCHAR(50),
    citizen_last_name VARCHAR(50),
    request_type VARCHAR(50),
    description VARCHAR(750),
    status VARCHAR(20)
);

INSERT IGNORE INTO residents (request_id, citizen_first_name, citizen_last_name, request_type, description, status)
VALUES
    (6, 'Nico', 'Mashego', 'Property Rates', 'Requesting proof of payment for rates and taxes', 'Successful'),
    (3, 'Liam', 'Naidoo', 'Other', 'Inquiring a statement please.', 'Successful'),
    (2, 'Sarah', 'Jenkins', 'Infrastructure', 'Reporting cable theft.', 'In Progress'),
    (1, 'Thabo', 'Mokoena', 'Property Rates', 'Rates account balance inquiry.', 'In Progress');

SELECT * FROM residents;
