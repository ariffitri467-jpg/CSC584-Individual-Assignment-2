-- ============================================================
-- CSC584 Individual Assignment 2 - Profile Management System
-- Database script (MySQL 5.7 / 8.x)
-- Run:  mysql -u root -p < database.sql
-- ============================================================

CREATE DATABASE IF NOT EXISTS StudentProfilesDB
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE StudentProfilesDB;

DROP TABLE IF EXISTS Profile;

CREATE TABLE Profile (
    studentID     VARCHAR(20)  NOT NULL,
    name          VARCHAR(100) NOT NULL,
    programme     VARCHAR(100) NOT NULL,
    email         VARCHAR(100) NOT NULL,
    hobbies       VARCHAR(255) DEFAULT NULL,
    introduction  VARCHAR(500) DEFAULT NULL,
    createdAt     TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (studentID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Sample data
INSERT INTO Profile (studentID, name, programme, email, hobbies, introduction) VALUES
('2025508407', 'Muhammad Arif Fitri Bin Suhaimi', 'CDCS240', 'arif@example.com',
 'Gaming, Football, Coding', 'Computer science student who enjoys building web applications.'),
('2025123456', 'Nur Aisyah Binti Ahmad', 'CDCS240', 'aisyah@example.com',
 'Reading, Badminton', 'I love reading and learning new programming languages.'),
('2024765432', 'Lim Wei Jie', 'CDCS230', 'weijie@example.com',
 'Photography, Gaming', 'Interested in UI design and photography.'),
('2024998877', 'Siti Hajar Binti Omar', 'CDCS251', 'hajar@example.com',
 'Cooking, Reading, Travelling', 'Aspiring database administrator who loves to travel.');
