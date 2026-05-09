# BJWA Exam - Spring Boot Employee API

Ứng dụng Spring Boot nhỏ lưu nhân viên trong một `Map` (in-memory) và hỗ trợ các thao tác REST CRUD.

**Endpoints**
- GET  `/api/employees` — Lấy danh sách tất cả nhân viên
- GET  `/api/employees/{id}` — Lấy nhân viên theo `Employee ID` (path parameter)
- POST `/api/employees` — Tạo nhân viên mới (body JSON). Nếu không gửi `id`, server sẽ tạo UUID.
- PUT  `/api/employees/{id}` — Cập nhật thông tin nhân viên (không đổi `id`)
- DELETE `/api/employees/{id}` — Xóa nhân viên

Ví dụ body JSON:

{
  "name": "Le Van C",
  "email": "c@example.com",
  "location": "Da Nang"
}

**Build & Run (máy có Java 17 & Maven):**

```bash
mvn clean package
java -jar target/bjwa-exam-0.0.1-SNAPSHOT.jar
```

Hoặc chạy trực tiếp trong IDE (IntelliJ/Eclipse) bằng class `com.bjwa.employee.EmployeeApplication`.

**Test nhanh bằng curl**

```bash
# GET all
curl -s http://localhost:8080/api/employees | jq

# GET by id
curl http://localhost:8080/api/employees/1

# POST create
curl -X POST -H "Content-Type: application/json" -d '{"name":"Test","email":"t@example.com","location":"Hanoi"}' http://localhost:8080/api/employees

# PUT update (id = 1)
curl -X PUT -H "Content-Type: application/json" -d '{"name":"Updated","email":"u@example.com","location":"Hanoi"}' http://localhost:8080/api/employees/1

# DELETE
curl -X DELETE http://localhost:8080/api/employees/1
```

Nếu muốn, tôi có thể thêm hướng dẫn Postman collection hoặc chuyển lưu trữ sang MySQL sau.
