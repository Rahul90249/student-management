STUDENT MANAGEMENT - EXPERIMENTS 1, 2 AND 3
JDK 21 | IntelliJ IDEA | Spring Boot | Maven

IMPORTANT
This project was created by continuing the project you uploaded.
The original package name, pom.xml, application.properties, main application
class, /hello endpoint and /student endpoint have been preserved.
Experiment 3 CRUD operations are added to the existing HelloController.

OPEN IN INTELLIJ
1. Extract this ZIP file.
2. In IntelliJ IDEA, choose File > Open.
3. Select the extracted StudentManagement_Experiment1_2_3 folder.
4. If asked, trust/open the project and load it as a Maven project.
5. Set Project SDK to JDK 21 (File > Project Structure > Project).
6. Wait for Maven dependencies to finish downloading.
7. Run StudentManagementApplication.java.
8. The application uses port 8081.

TEST IN BROWSER
http://localhost:8081/hello
http://localhost:8081/student
http://localhost:8081/students
http://localhost:8081/students/1

CRUD TESTS (run in Windows CMD)

CREATE - POST
curl -X POST http://localhost:8081/students -H "Content-Type: application/json" -d "{\"id\":4,\"name\":\"Neha\",\"email\":\"neha@example.com\"}"

READ ALL - GET
curl http://localhost:8081/students

READ BY ID - GET
curl http://localhost:8081/students/2

UPDATE - PUT
curl -X PUT http://localhost:8081/students/2 -H "Content-Type: application/json" -d "{\"id\":2,\"name\":\"Priya Sharma\",\"email\":\"priya.sharma@example.com\"}"

DELETE - DELETE
curl -X DELETE http://localhost:8081/students/3

CHECK 404 AFTER DELETE
curl -i http://localhost:8081/students/3

NOTE
The students are stored in an ArrayList in application memory, not in a database.
Changes disappear when the application is stopped/restarted.
Use unique IDs when adding students.
