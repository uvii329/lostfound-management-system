# Lost & Found Management System

A backend web application developed using Spring Boot that provides RESTful APIs for managing lost and found items. The system demonstrates CRUD operations, Spring Data JPA integration, H2 database management, and REST API testing using Postman.

## Features

- Add new lost or found items
- View all items
- Search an item by ID
- Update existing item details
- Delete items
- H2 in-memory database
- RESTful API architecture

## Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- Postman


## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /items | Create a new item |
| GET | /items | Retrieve all items |
| GET | /items/{id} | Retrieve item by ID |
| PUT | /items/{id} | Update an existing item |
| DELETE | /items/{id} | Delete an item |

## Database

H2 In-Memory Database

H2 Console

```
http://localhost:8080/h2-console
```

JDBC URL

```
jdbc:h2:mem:lostfounddb
```

Username

```
sa
```

Password

```
(blank)
```

## Running the Project

```bash
mvn spring-boot:run
```

Application URL

```
http://localhost:8080
```

## Future Improvements

- User authentication using Spring Security
- MySQL database integration
- Search and filter functionality
- File/image upload for lost items
- Responsive frontend using React
- Docker deployment

## Author

**Uvini Samarakoon**
