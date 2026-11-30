
# Hospital Management System

## 1. Project Overview

The Hospital Management System is a web-based application developed to manage patient information efficiently. It provides functionality to register patients, view patient records, update details, delete records, and generate patient reports.

The application uses Spring Boot for backend development, MySQL for database management, and HTML, CSS, Bootstrap, and JavaScript for the frontend.

## 2. Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Web
- MySQL 8.0
- HTML5
- CSS3
- Bootstrap 5
- JavaScript
- Maven
- Eclipse IDE
- Postman

## 3. Main Features

- Patient Registration
- View All Patients
- Search Patient by ID
- Update Patient Information
- Delete Patient Records
- Admission Date Range Reports
- Reports Based on Ailment
- Reports Based on Assigned Doctor
- Input Validation
- RESTful API Integration
- MySQL Database Connectivity

## 4. Patient Information

The system stores the following patient details:

| Field | Description |
|---|---|
| PatientID | Unique patient ID |
| PatientName | Patient's name |
| Age | Patient's age |
| Gender | Patient's gender |
| AdmissionDate | Date of admission |
| Ailment | Patient's health complaint |
| AssignedDoctor | Assigned doctor's name |

## 5. REST API Endpoints

Base URL: `http://localhost:8081/api/v1/patients`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/` | Register patient |
| GET | `/` | Get all patients |
| GET | `/{id}` | Get patient by ID |
| PUT | `/{id}` | Update patient |
| DELETE | `/{id}` | Delete patient |
| GET | `/reports/admissions?start=&end=` | Admission date report |
| GET | `/reports/ailment?ailment=` | Ailment report |
| GET | `/reports/doctor?doctor=` | Doctor report |

## 6. Database Configuration

Database Name: `hospital_db`

Table Name: `Patients`

Configure your MySQL username and password in:

`src/main/resources/application.properties`

Do not upload database passwords to GitHub.

## 7. How to Run the Project

1. Install Java 21 and Eclipse IDE.
2. Install MySQL Server.
3. Create the database named `hospital_db`.
4. Import the project into Eclipse as an Existing Maven Project.
5. Configure MySQL credentials in `application.properties`.
6. Run `HospitalManagementSystemApplication.java`.
7. Open the browser and visit:

   `http://localhost:8081/`

## 8. Testing

The REST APIs can be tested using Postman.

The frontend can be tested through the browser.

## 9. Project Outcome

The Hospital Management System provides an organized way to maintain patient records and generate reports. It demonstrates the practical implementation of Java, Spring Boot, REST APIs, MySQL, and frontend technologies.
