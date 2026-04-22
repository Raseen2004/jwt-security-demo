# 🔐 JWT Security Demo (Spring Boot)

A simple **Spring Boot + Spring Security + JWT** project for beginners to understand how authentication works using JSON Web Tokens.

---

## 🚀 Features

* User login with username & password
* Generate JWT token
* Secure APIs using Spring Security
* Stateless authentication (no sessions)
* Easy-to-understand structure

---

## 🛠️ Tech Stack

* Java 17+
* Spring Boot
* Spring Security
* JWT (io.jsonwebtoken)

---

## 📁 Project Structure

```
src/main/java/com/example/jwtsecuritydemo/
│
├── config/
│   └── SecurityConfig.java
│
├── controller/
│   ├── AuthController.java
│   └── HelloController.java
│
├── security/
│   └── JwtFilter.java
│
├── util/
│   └── JwtUtil.java
│
└── JwtSecurityDemoApplication.java
```

---

## 🔑 How It Works

1. User logs in via `/auth/login`
2. Server generates a JWT token
3. Client sends token in headers:

   ```
   Authorization: Bearer <token>
   ```
4. JwtFilter validates the token
5. Access is granted to protected APIs

---

## 📡 API Endpoints

### 🔓 Public API

```
GET /public
```

---

### 🔐 Login API

```
POST /auth/login
```

#### Request Body:

```json
{
  "username": "user",
  "password": "password"
}
```

#### Response:

```
JWT_TOKEN
```

---

### 🔒 Protected API

```
GET /private
```

#### Header:

```
Authorization: Bearer <your_token>
```

---

## ▶️ Run the Project

```bash
mvn spring-boot:run
```

---

## 🧪 Testing (Postman)

1. Call `/auth/login` → copy token
2. Call `/private` → add token in header
3. You should get secured response

---

## 📦 Dependencies

Make sure you include:

* `jjwt-api`
* `jjwt-impl`
* `jjwt-jackson`

---

## ⚠️ Note

* This is a **basic demo project**
* No database or user service is used
* Credentials are hardcoded for simplicity

---

## 💡 Future Improvements

* Add database (MySQL/PostgreSQL)
* Use Spring Security UserDetailsService
* Add refresh tokens
* Role-based authorization

---

## 📜 License

This project is for learning purposes.
