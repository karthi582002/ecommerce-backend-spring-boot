# 🛒 Ecommerce Backend – Spring Boot & Docker

A production-ready **Ecommerce Backend API** built using **Spring Boot**, **PostgreSQL**, and **Docker**, following real-world backend architecture, secure configuration, and clean coding practices.

This project is designed for **learning, interviews, and production-style backend development**.

  ---

## 🚀 Features

- RESTful ecommerce APIs
- Order & Order Items management
- Proper JPA entity relationships
- PostgreSQL integration
- Environment-based configuration
- Docker & Docker Compose support
- Multi-stage Docker build (optimized image)
- Production profile configuration
- Secure handling of secrets (no hardcoding)

  ---

## 🧱 Tech Stack

| Layer | Technology |
  |-----|-----------|
| Language | Java 21 |
| Framework | Spring Boot |
| ORM | Spring Data JPA, Hibernate |
| Database | PostgreSQL |
| Build Tool | Maven |
| Containerization | Docker, Docker Compose |
| Configuration | Environment Variables |
| Security | JWT (config-based) |

  ---

## 📂 Project Structure

ecommerce-backend/  
├── Dockerfile  
├── docker-compose.yml  
├── .gitignore  
├── pom.xml  
├── mvnw  
├── src/  
│   ├── main/  
│   │   ├── java/com/karthi/ecommerce/  
│   │   │   ├── controller/  
│   │   │   ├── service/  
│   │   │   ├── repository/  
│   │   │   ├── entity/  
│   │   │   └── dto/  
│   │   └── resources/  
│   │       ├── application.properties  
│   │       └── application-prod.properties  
└── README.md

  ---

## ⚙️ Environment Variables

Create a `.env` file in the project root  
⚠️ **Do NOT commit this file**

PDB_USERNAME=postgres  
PDB_PASSWORD=postgres  
JWT_SECRET=your_jwt_secret

  ---

## 🐳 Run Using Docker (Recommended)

### Build and start containers

docker-compose up --build

### Services

- Spring Boot API → http://localhost:8080
- PostgreSQL → localhost:5432

  ---

## 🧪 Sample API Request (Postman)

### Create Order

POST /api/orders

{
"orderItems": [
{
"productId": 1,
"quantity": 2
}
]
}

  ---

## 🗄 Database Connection (Docker)

Inside Docker, the application connects using:

jdbc:postgresql://ecommerce-db:5432/ecommerce

> `ecommerce-db` is the Docker service name, not `localhost`.

  ---

## 🔐 Security Practices

- No credentials hardcoded
- Secrets handled via environment variables
- `.env` excluded using `.gitignore`
- Backend is the single source of truth
- Frontend sends only product ID and quantity

  ---

## 🧠 Design Decisions

- Backend calculates price, tax, and totals
- Order items store a snapshot of product data
- Prevents client-side data tampering
- Clean separation of layers (Controller, Service, Repository)

  ---

## 🏗 Run Without Docker (Local)

mvn clean package  
java -jar target/ecommerce-0.0.1-SNAPSHOT.jar

  ---

## 📌 Future Improvements

- JWT authentication & authorization
- User & role management
- Payment gateway integration
- Flyway database migrations
- CI/CD with GitHub Actions
- Cloud deployment (AWS / Render / Railway)

  ---

## 👨‍💻 Author


**Karthikeyan M** | [Portfolio](https://karthikeyan.selfmade.technology/) <br>
Fullstack Developer 
  ---

## 📄 License

This project is intended for educational and demonstration purposes.
