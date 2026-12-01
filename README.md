# Student Management project

I built this Spring Boot project to manage student records and the courses linked to them. The application stores the records in MySQL. A client can send requests to its REST APIs to add a student, look up a record, update details, or delete a record.

## Features

- Add a new student and view the list of students.
- Find a student by ID or search by name or email.
- Update or delete an existing student record.
- Add courses for a student and view course details.
- Validate student details before saving them.
- Require authentication for student and course endpoints.

## Technologies Used

- **Java 21 and Spring Boot** for the backend
- **Spring Data JPA and Hibernate** for working with the database
- **MySQL** for storing student and course records
- **Spring Security** for authentication
- **Maven** for managing dependencies and building the project
- **IntelliJ IDEA** for development

## How the Application Works

The controller receives a request from the client and calls the repository. Spring Data JPA and Hibernate handle the database operation in MySQL. The controller then returns the result to the client.

For example, when a client sends GET /students/1, the controller asks the repository for the student with ID 1. If that student exists, the client receives the record as JSON.

## How to Run the Project

1. Open the project folder in IntelliJ IDEA and select JDK 21.
2. Let IntelliJ load the Maven dependencies from pom.xml.
3. Start MySQL Server and run this query in MySQL Workbench:

 
