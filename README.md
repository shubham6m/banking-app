# 🏦 Banking Application (Spring Boot + Thymeleaf + MySQL)

A full-stack banking management web application built with **Spring Boot**, **Spring Data JPA**, **Thymeleaf**, and **MySQL**. It supports full CRUD account operations, deposits, and withdrawals through both a clean server-rendered web interface and a RESTful JSON API.

**Live Demo:** [https://banking-app-shubham6m.up.railway.app/](https://banking-app-shubham6m.up.railway.app/)

---

## ✨ Features

* **Account Management:** Create new bank accounts with an account holder name and initial balance, view all accounts in real time, and delete accounts.
* **Transactions:** Deposit funds into or withdraw funds from any account by Account ID with validation and balance checks.
* **Interactive Web UI:** Responsive Thymeleaf frontend with collapsible action forms and user-friendly success/error alert banners.
* **Dual Architecture:**
  * **Server-Side Web UI (`AccountViewController`):** Renders HTML pages via Thymeleaf (`/` and `/ui/accounts/...`) with `RedirectAttributes` flash messaging.
  * **RESTful JSON API (`AccountController`):** Exposes standard JSON endpoints (`/api/accounts`) for external integrations or API testing.
* **Modern Java DTOs:** Uses Java `record` (`AccountDto`) for clean, immutable data transfer between layers.

---

## 🛠️ Tech Stack

* **Backend:** Java, Spring Boot, Spring Web MVC, Spring Data JPA (Hibernate)
* **Frontend:** Thymeleaf, HTML5, CSS3, Vanilla JavaScript
* **Database:** MySQL 8+
* **Build Tool:** Maven (`mvnw` wrapper included)
* **Deployment:** GitHub + Railway (App Service & Hosted MySQL)

---

## 📂 Project Structure

```text
banking-app/
├── src/
│   ├── main/
│   │   ├── java/com/example/banking/
│   │   │   ├── controller/
│   │   │   │   ├── AccountController.java        # JSON REST API endpoints
│   │   │   │   └── AccountViewController.java    # Thymeleaf UI routes & exception handling
│   │   │   ├── dto/
│   │   │   │   └── AccountDto.java               # Java record DTO
│   │   │   ├── entity/
│   │   │   │   └── Account.java                  # JPA Entity mapped to MySQL
│   │   │   ├── mapper/
│   │   │   │   └── AccountMapper.java            # Entity <-> DTO mapper
│   │   │   ├── repository/
│   │   │   │   └── AccountRepository.java        # Spring Data JPA repository
│   │   │   ├── service/
│   │   │   │   ├── AccountService.java           # Service interface
│   │   │   │   └── impl/AccountServiceImpl.java  # Business logic (deposit, withdraw, CRUD)
│   │   │   └── BankingAppApplication.java        # Application entry point
│   │   └── resources/
│   │       ├── templates/
│   │       │   └── index.html                    # Main Thymeleaf dashboard UI
│   │       └── application.properties            # Environment-driven configuration
├── pom.xml
└── README.md
```

---

## 🔌 API Endpoints

### Web UI Routes (`AccountViewController`)

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/` | Render main dashboard with all accounts |
| `POST` | `/ui/accounts` | Create a new bank account |
| `POST` | `/ui/accounts/deposit` | Deposit funds into an account |
| `POST` | `/ui/accounts/withdraw` | Withdraw funds from an account |
| `POST` | `/ui/accounts/{id}/delete` | Delete an account by ID |

### REST API Routes (`AccountController`)

| Method | Endpoint | Description | Request Body Example |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/accounts` | Get all accounts | — |
| `GET` | `/api/accounts/{id}` | Get account by ID | — |
| `POST` | `/api/accounts` | Create a new account | `{"accountHolderName": "Rohan Sharma", "balance": 5000.0}` |
| `PUT` | `/api/accounts/{id}/deposit` | Deposit into an account | `{"amount": 1000.0}` |
| `PUT` | `/api/accounts/{id}/withdraw` | Withdraw from an account | `{"amount": 500.0}` |
| `DELETE` | `/api/accounts/{id}` | Delete an account | — |

---

## 🚀 Running Locally

### 1. Prerequisites
* **Java 17+** installed
* **MySQL** running locally (e.g., on `localhost:3306`)

### 2. Configure Environment Variables
Create a local MySQL database (e.g., `banking_app`) and set the required environment variables before running:

**Windows (Command Prompt):**
```cmd
set SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/banking_app
set SPRING_DATASOURCE_USERNAME=root
set SPRING_DATASOURCE_PASSWORD=your_local_password
```

**macOS / Linux:**
```bash
export SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/banking_app
export SPRING_DATASOURCE_USERNAME=root
export SPRING_DATASOURCE_PASSWORD=your_local_password
```

### 3. Run the Application
```bash
./mvnw spring-boot:run
```
*(On Windows, use `mvnw.cmd spring-boot:run`.)*

Open [http://localhost:8080/](http://localhost:8080/) in your browser.

---

## ☁️ Deployment (Railway)

This project is configured for zero-hardcoded-secrets cloud deployment via environment variables in `src/main/resources/application.properties`:

```properties
spring.application.name=banking-app
spring.datasource.url=${SPRING_DATASOURCE_URL}
spring.datasource.username=${SPRING_DATASOURCE_USERNAME}
spring.datasource.password=${SPRING_DATASOURCE_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
server.port=${PORT:8080}
```

To deploy your own instance:
1. Push this repository to GitHub.
2. Create a **MySQL** database service and a **GitHub Repo** web service in the same Railway project.
3. Configure `SPRING_DATASOURCE_URL` (`jdbc:mysql://<host>:<port>/<database>`), `SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD` in the app service variables.
4. Generate a public domain on port `8080`.

Some screenshots for the application : 
1. Home page
<img width="1354" height="417" alt="image" src="https://github.com/user-attachments/assets/60d2ccfe-1793-468e-a284-496c958c9eec" />

2. Create Account
<img width="963" height="510" alt="image" src="https://github.com/user-attachments/assets/a5cddb53-c3ec-4f84-9793-d440f9715dc4" />

3. Deposit Money
<img width="966" height="567" alt="image" src="https://github.com/user-attachments/assets/9ec1aef1-982d-40f1-916c-d9f901d39aca" />

4. Withdraw Money
<img width="956" height="563" alt="image" src="https://github.com/user-attachments/assets/0baf08c1-9634-4b67-be0a-a341eb729b0b" />
