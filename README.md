# CSW Employee Web Service

Spring Boot application for the CSW practical test. It stores employees in an H2 database and provides a web page to test the required service methods.

## Required Methods

- `getEmployees`: `GET /api/employees`
- `addEmployees(Employee e)`: `POST /api/employees`
- `updateEmployee(Employee e)`: `PUT /api/employees/{id}`

`Employee` has `id`, `name`, and `salary`.

## Database

The app creates an `employees` table automatically through JPA and stores data in `./data/employees_db`.

H2 console: `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:file:./data/employees_db`
- User: `sa`
- Password: empty

## Run

If Maven is installed:

```powershell
mvn spring-boot:run
```

In this workspace, Maven is not in PATH, so you can use the existing wrapper from the nearby Spring project:

```powershell
D:\T2410E\ky_4\t2410e_spring-main\mvnw.cmd -f D:\T2410E\ky_4\CSW\pom.xml spring-boot:run
```

Open `http://localhost:8080`.

## Test

```powershell
D:\T2410E\ky_4\t2410e_spring-main\mvnw.cmd -f D:\T2410E\ky_4\CSW\pom.xml test
```
