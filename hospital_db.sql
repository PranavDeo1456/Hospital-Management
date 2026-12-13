DROP DATABASE hospital_db;
CREATE DATABASE hospital_db;

USE hospital_db;

-- PATIENT TABLE
CREATE TABLE Patient (
    patient_id INT PRIMARY KEY,
    patient_name VARCHAR(50),
    age INT,
    contact VARCHAR(50) UNIQUE
);

-- DOCTOR TABLE
CREATE TABLE Doctor (
    doctor_id INT PRIMARY KEY,
    doctor_name VARCHAR(50),
    specialization VARCHAR(100)
);

-- APPOINTMENT TABLE
CREATE TABLE Appointment (
    appointment_id INT AUTO_INCREMENT PRIMARY KEY,
    patient_id INT,
    doctor_id INT,
    appointment_date DATE,
    FOREIGN KEY (patient_id) REFERENCES Patient(patient_id),
    FOREIGN KEY (doctor_id) REFERENCES Doctor(doctor_id)
);

-- INSERT PATIENTS
INSERT INTO Patient VALUES
(1, 'Rahul Sharma', 25, '9876543210'),
(2, 'Amit Patil', 45, '9876543211'),
(3, 'Sneha More', 32, '9876543212'),
(4, 'Priya Shah', 55, '9876543213'),
(5, 'Rohan Desai', 60, '9876543214');

-- INSERT DOCTORS
INSERT INTO Doctor VALUES
(1, 'Dr. Amit Kulkarni', 'Cardiologist'),
(2, 'Dr. Neha Sharma', 'Dermatologist'),
(3, 'Dr. Raj Mehta', 'Neurologist');

-- INSERT APPOINTMENTS
INSERT INTO Appointment
(patient_id, doctor_id, appointment_date)
VALUES
(1, 1, '2026-12-20'),
(2, 2, '2026-12-21'),
(3, 3, '2026-12-22');

-- DISPLAY ALL RECORDS
SELECT * FROM Patient;
SELECT * FROM Doctor;
SELECT * FROM Appointment;

-- DISPLAY APPOINTMENTS WITH PATIENT AND DOCTOR NAMES
SELECT
    a.appointment_id,
    p.patient_name,
    d.doctor_name,
    a.appointment_date
FROM Appointment a
JOIN Patient p ON a.patient_id = p.patient_id
JOIN Doctor d ON a.doctor_id = d.doctor_id;
USE hospital_db;

SELECT * FROM Patient;
SELECT DATABASE();

SELECT * FROM hospital_db.Patient;

SELECT * FROM hospital_db.Patient
WHERE patient_id = 105;