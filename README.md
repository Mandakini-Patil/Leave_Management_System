

# Leave Management System

A simple Leave Management System built using *Spring Boot* and *MySQL*.  
This project manages employees and their leave requests.

---

## Features
- Add employees
- Submit leave requests
- Approve or reject leave requests
- Track leave balances

---

## Tech Stack
- Java  
- Spring Boot  
- Spring Data JPA  
- MySQL  
- Maven  
- Eclipse IDE  

---

## How to Run
1. Clone the repository:
   ```bash
   git clone https://github.com/Mandakini-Patil/Leave_Management_System.git

2. Import the project into Eclipse as a Maven project.


3. Create a database in MySQL:

CREATE DATABASE leave_management;


4. Update application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/leave_management
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update


5. Run the application:

Start LeaveManagementSystemApplication.java

Access the app at: http://localhost:8080


---

Project Structure

src/main/java/com/example/leavemanagement
 ┣ entity/        → JPA Entities  
 ┣ repository/    → Data Access Layer  
 ┣ service/       → Business Logic  
 ┣ controller/    → REST APIs  
 ┗ LeaveManagementSystemApplication.java


Database pictures of tables
<img width="1920" height="1080" alt="Screenshot 2025-08-18 192031" src="https://github.com/user-attachments/assets/c802e390-fbec-43f0-a908-a922a5165545" />

<img width="1920" height="1080" alt="Screenshot 2025-08-18 193113" src="https://github.com/user-attachments/assets/f4a0a2a3-6503-48fc-b463-2e71f9d03b36" />

<img width="1920" height="1080" alt="Screenshot 2025-08-19 180130" src="https://github.com/user-attachments/assets/e34a04eb-320a-4681-9942-c95ec1d89f0a" />

<img width="1920" height="1080" alt="Screenshot 2025-08-19 180154" src="https://github.com/user-attachments/assets/d13a4172-82c9-4a57-ad18-6b930d3fbad0" />

<img width="1920" height="1080" alt="Screenshot 2025-08-19 181411" src="https://github.com/user-attachments/assets/d478dfa0-814f-47cf-a5cc-c7cc3a6545df" />

<img width="1920" height="1080" alt="Screenshot 2025-08-19 181622" src="https://github.com/user-attachments/assets/18d6f2c4-69fc-4aa3-9790-1283d78403c1" />

Postman Pictures
<img width="1920" height="1080" alt="Screenshot 2025-08-18 191949" src="https://github.com/user-attachments/assets/09f743ab-18f8-49ac-bd84-d99885b9391c" />

<img width="1920" height="1080" alt="Screenshot 2025-08-18 193053" src="https://github.com/user-attachments/assets/fff29270-87e4-48c3-9eb9-898d5786c05d" />

<img width="1920" height="1080" alt="Screenshot 2025-08-19 180115" src="https://github.com/user-attachments/assets/fba902a8-245a-49c5-a5c8-a63c6745b022" />

<img width="1920" height="1080" alt="Screenshot 2025-08-19 181442" src="https://github.com/user-attachments/assets/4f365da6-65a5-4d03-85d8-7a1996686e1a" />

<img width="1920" height="1080" alt="Screenshot 2025-08-19 181557" src="https://github.com/user-attachments/assets/f9db196b-ee74-4d90-8f84-442bcc4572f8" />

<img width="1920" height="1080" alt="Screenshot 2025-08-19 182631" src="https://github.com/user-attachments/assets/883c95f7-0a28-419f-b2d2-2bec811c2863" />

<img width="1920" height="1080" alt="Screenshot 2025-08-19 182750" src="https://github.com/user-attachments/assets/4ac2f62d-e63f-4196-9802-6c328ebaeaaf" />

<img width="1920" height="1080" alt="Screenshot 2025-08-19 183154" src="https://github.com/user-attachments/assets/da92d510-4955-4483-b429-23b030561451" />

<img width="1920" height="1080" alt="Screenshot 2025-08-19 183306" src="https://github.com/user-attachments/assets/dbc97409-b5da-4c77-a513-4e6c0c9c77e2" />



















