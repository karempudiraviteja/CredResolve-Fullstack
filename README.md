 # **📘 Expense Sharing Application (Splitwise-like Backend)**
## Overview

This project is a simplified backend implementation of an expense sharing application, similar to Splitwise.
It allows users to create groups, add shared expenses, track balances, and settle dues.

The focus of this implementation is on clear business logic, clean data modeling, and correct balance calculation, rather than UI or persistence.

## 🎯 Objectives

 ### The system supports:

Creating users

Creating groups

Adding shared expenses

Tracking who owes whom

Settling outstanding dues

 ### Supported split types:

Equal split

Exact amount split

Percentage split

## 🛠️ Tech Stack

Java 17+

Spring Boot

Spring Web

In-memory data structures (HashMap)

Maven

Postman (for API testing)

No database is used in this implementation.

## 🧱 System Design
Core Components

User – Represents a participant in expenses

Group – Collection of users sharing expenses

Expense – Represents a shared cost

Balance Sheet – Tracks who owes whom

## 📊 Balance Tracking Design

Balances are stored using the following structure:

Map<FromUser, Map<ToUser, Amount>>


Example:

balances["U2"]["U1"] = 200


Meaning:

User U2 owes User U1 ₹200

This structure:

Avoids redundant calculations

Makes settlement simple

Clearly represents financial responsibility

## 🔄 Expense Split Logic
### 1. Equal Split

The total expense amount is divided equally among all participants.

Example:

Amount: 600
Users: 3
Each owes: 200

### 2. Exact Split

Each user pays an explicitly defined amount.

Example:

{
  "U1": 200,
  "U2": 200,
  "U3": 200
}

### 3. Percentage Split

Each user pays based on a percentage of the total amount.
Percentages are converted into exact amounts before processing.

Example:

Total: 1000
U1 → 50% → 500
U2 → 30% → 300
U3 → 20% → 200

## 💸 Settlement Logic

Settlement clears the outstanding balance between two users.

If:

U2 owes U1 ₹200


After settlement:

U2 owes U1 ₹0


The balance entry is removed from the balance sheet.

## 🌐 API Endpoints
Create User
POST /users

{
  "id": "U1",
  "name": "Ravi",
  "email": "ravi@gmail.com"
}

Create Group
POST /groups?id=G1&name=Trip

[
  { "id": "U1", "name": "Ravi", "email": "ravi@gmail.com" },
  { "id": "U2", "name": "Rahul", "email": "rahul@gmail.com" }
]

Add Expense
POST /expenses

{
  "id": "E1",
  "groupId": "G1",
  "amount": 600,
  "paidBy": { "id": "U1" },
  "splitType": "EXACT",
  "splitDetails": {
    "U1": 200,
    "U2": 200,
    "U3": 200
  }
}

Get User Balances
GET /balances/{userId}


Example:

GET /balances/U2


Response:

{
  "U1": 200
}

Settle Balance
POST /balances/settle?fromUser=U2&toUser=U1


Response:

Settled ₹200 from U2 to U1

## ⚠️ Assumptions

Single payer per expense

Currency is INR

No authentication or authorization

No concurrency handling

No data persistence across server restarts

Expenses are settled fully (no partial settlement)

## 🔁 Data Persistence Note

This application uses in-memory storage, so all data is lost when the server restarts.

This was a deliberate design decision to:

Keep the implementation simple

Focus on core business logic

Avoid unnecessary infrastructure for this assignment

In a production system, a database layer (e.g., PostgreSQL with JPA) can be added without changing the core logic.

## 🚀 How to Run the Application
mvn clean
mvn spring-boot:run


### The application starts on:

http://localhost:8080

## 🧠 Design Rationale

In-memory approach improves clarity and speed of development

Balance representation is intuitive and efficient

Business logic is isolated from infrastructure concerns

Easy to extend for persistence or UI in future

## 📌 Future Enhancements

Database persistence (JPA + PostgreSQL)

Partial settlements

Balance simplification

Authentication & authorization

REST validation and error handling

Frontend UI
