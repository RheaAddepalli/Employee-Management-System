# 🏢 Employee Management System
### Java Full Stack Project | Spring Boot + H2 + HTML/CSS/JS

---

## 🛠️ Tech Stack
| Layer | Technology |
|-------|-----------|
| Backend | Java 17, Spring Boot 3.2 |
| Database | H2 (in-memory SQL, auto-setup) |
| ORM | Spring Data JPA + Hibernate |
| Frontend | HTML5, CSS3, Vanilla JavaScript |
| Build | Maven |

---

## 🚀 How to Run (2 steps)

### Prerequisites
- Java 17+
- Maven 3.8+

### Step 1 — Build
```bash
cd EmployeeMS
mvn clean install
```

### Step 2 — Run
```bash
mvn spring-boot:run
```

### Step 3 — Open browser
```
http://localhost:8080
```

### (Optional) View SQL Database
```
http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:emsdb
Username: sa
Password: (leave blank)
```

---

## 📋 Features
- ✅ **Add / Edit / Delete** employees
- ✅ **Search** by name, department, or role (SQL LIKE query)
- ✅ **Filter** by department
- ✅ **Dashboard** with department-wise employee count & avg salary
- ✅ **Status tracking** (Active / Inactive)
- ✅ **REST API** with full CRUD endpoints

---

## 🔗 API Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get by ID |
| POST | `/api/employees` | Add new employee |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |
| GET | `/api/employees/search?keyword=` | Search employees |
| GET | `/api/employees/filter?department=` | Filter by dept |
| GET | `/api/employees/stats` | Dashboard stats |

---

## 📁 Project Structure
```
EmployeeMS/
├── pom.xml
└── src/main/
    ├── java/com/ems/
    │   ├── EmployeeManagementApplication.java  ← Entry point
    │   ├── model/Employee.java                 ← Entity / DB table
    │   ├── repository/EmployeeRepository.java  ← SQL queries (JPA)
    │   ├── service/EmployeeService.java        ← Business logic
    │   └── controller/EmployeeController.java  ← REST API
    └── resources/
        ├── application.properties              ← DB config
        ├── data.sql                            ← Sample data
        └── static/index.html                  ← Frontend UI
```
