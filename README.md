# COINOVAX

**COINOVAX** is a Java-based personal finance management application designed to manage users, income, expenses, and budgets through a database-backed system.

## 📌 Project Overview

COINOVAX provides a structured way for users to:

- Register and log in
- Manage user accounts
- Record income
- Record expenses
- Organize transactions by category
- Create and manage budgets
- View financial information and summaries
- Store financial data in a MySQL database

The project is implemented in **Java** and uses **JDBC** for MySQL database connectivity.

---

## 🛠️ Technology Stack

| Technology | Usage |
|---|---|
| Java | Application development |
| JDBC | Database connectivity |
| MySQL | Data persistence |
| IntelliJ IDEA | Development environment |
| MySQL Connector/J | MySQL JDBC driver |

---

## 📂 Project Structure

```text
COINOVAX/
│
├── src/
│   ├── coinovaX.java
│   │
│   ├── code/
│   │   ├── Deshbord.java
│   │   ├── inputValidator.java
│   │   ├── LoginPage.java
│   │   ├── MainMenu.java
│   │   ├── RegistrationPage.java
│   │   └── Validation.java
│   │
│   ├── DAOS/
│   │   ├── BudgetDAO.java
│   │   ├── ExpenseDAO.java
│   │   ├── IncomeDAO.java
│   │   ├── UserDAO.java
│   │   └── config/
│   │       └── DBConnection.java
│   │
│   ├── exception/
│   │   ├── DatabaseException.java
│   │   └── ValidationException.java
│   │
│   └── model/
│       ├── Budget.java
│       ├── Expense.java
│       ├── Income.java
│       └── User.java
│
├── .gitignore
└── COINOVAX.iml
```

---

## 🧱 Architecture

The project follows a layered structure:

### 1. Presentation / Application Layer

Located in:

```text
src/code/
```

This layer handles the application's menus and user interaction.

Main classes include:

- `MainMenu`
- `LoginPage`
- `RegistrationPage`
- `Deshbord`
- `inputValidator`
- `Validation`

### 2. Model Layer

Located in:

```text
src/model/
```

Model classes represent the application's core data:

- `User`
- `Income`
- `Expense`
- `Budget`

### 3. DAO Layer

Located in:

```text
src/DAOS/
```

DAO (Data Access Object) classes handle database operations.

- `UserDAO` — user-related database operations
- `IncomeDAO` — income-related database operations
- `ExpenseDAO` — expense-related database operations
- `BudgetDAO` — budget-related database operations

### 4. Database Configuration

Located in:

```text
src/DAOS/config/DBConnection.java
```

`DBConnection` manages the MySQL JDBC connection using a singleton-style connection manager.

### 5. Exception Handling

Located in:

```text
src/exception/
```

Custom exceptions are used for:

- Database errors
- Input/validation errors

---

## ✨ Main Features

### 👤 User Management

The application contains functionality for:

- User registration
- User login
- User information management
- User roles such as `ADMIN` and `USER`
- Security question and security answer fields

### 💰 Income Management

Income records contain information such as:

- Income ID
- User ID
- Category
- Amount
- Description
- Income date
- Creation timestamp

### 💸 Expense Management

Expense records contain:

- Expense ID
- User ID
- Category
- Amount
- Description
- Expense date
- Creation timestamp

The DAO layer also supports operations such as:

- Adding expenses
- Retrieving expenses by user
- Retrieving an expense by ID
- Deleting expenses
- Calculating monthly expense totals
- Calculating category-wise monthly expense totals
- Finding top expenses

### 📊 Budget Management

The `Budget` model supports:

- User-specific budgets
- Category-specific budgets
- Monthly budgets
- Yearly budgets
- Budget amount
- Spent amount

---

## 🗄️ Database Configuration

The current database connection configuration in `DBConnection.java` is:

```text
Database: coinovax
Host: localhost
Port: 3306
Username: root
Password: empty
```

The JDBC URL is configured as:

```text
jdbc:mysql://localhost:3306/coinovax
```

> **Important:** The database schema/SQL setup file is not included in the uploaded project structure. You must create/configure the required MySQL database and tables before running database-dependent functionality.

---

## ⚙️ Requirements

Before running COINOVAX, install:

1. **Java JDK**
2. **MySQL Server**
3. **MySQL Connector/J**
4. **IntelliJ IDEA** or another Java IDE

Recommended:

- JDK 17 or newer
- MySQL 8.x
- IntelliJ IDEA

---

## 🚀 Setup & Installation

### Step 1 — Clone or Extract the Project

Extract the project:

```text
COINOVAX/
```

Open the project in IntelliJ IDEA.

### Step 2 — Configure MySQL

Start your MySQL server.

Create the database:

```sql
CREATE DATABASE coinovax;
```

The application expects the database to be available at:

```text
localhost:3306
```

### Step 3 — Configure Database Credentials

Open:

```text
src/DAOS/config/DBConnection.java
```

Update these values if your MySQL configuration is different:

```java
private static final String URL = "jdbc:mysql://localhost:3306/coinovax";
private static final String USERNAME = "root";
private static final String PASSWORD = "";
```

For example:

```java
private static final String PASSWORD = "your_mysql_password";
```

**Do not commit real database passwords to a public Git repository.**

### Step 4 — Add MySQL Connector/J

Make sure the MySQL JDBC driver is available to the project.

The application uses:

```java
com.mysql.cj.jdbc.Driver
```

If the driver is missing, database connectivity will fail.

### Step 5 — Build the Project

Compile the Java source files and make sure there are no dependency or database configuration errors.

### Step 6 — Run the Application

The main entry point is:

```text
src/coinovaX.java
```

The application starts through:

```java
public static void main(String[] args)
```

and launches:

```java
MainMenu mainMenu = new MainMenu();
mainMenu.start();
```

---

## 🔄 Application Flow

```text
                    ┌─────────────────┐
                    │   coinovaX.java │
                    └────────┬────────┘
                             │
                             ▼
                    ┌─────────────────┐
                    │    MainMenu     │
                    └────────┬────────┘
                             │
                 ┌───────────┴───────────┐
                 ▼                       ▼
          ┌─────────────┐         ┌──────────────┐
          │ Registration│         │    Login     │
          └──────┬──────┘         └──────┬───────┘
                 │                       │
                 └───────────┬───────────┘
                             ▼
                    ┌─────────────────┐
                    │    Dashboard    │
                    └────────┬────────┘
                             │
              ┌──────────────┼──────────────┐
              ▼              ▼              ▼
        ┌──────────┐   ┌──────────┐   ┌──────────┐
        │  Income  │   │ Expenses │   │  Budget  │
        └────┬─────┘   └────┬─────┘   └────┬─────┘
             │              │              │
             └──────────────┼──────────────┘
                            ▼
                     ┌─────────────┐
                     │    DAO      │
                     └──────┬──────┘
                            ▼
                     ┌─────────────┐
                     │    MySQL    │
                     │  Database   │
                     └─────────────┘
```

---

## 🔐 Validation & Exception Handling

COINOVAX contains dedicated validation and exception classes.

### Validation

```text
Validation.java
inputValidator.java
```

These classes are used to validate application input.

### Custom Exceptions

```text
DatabaseException.java
ValidationException.java
```

These provide application-specific handling for database and validation errors.

---

## 🧩 Design Pattern / Concepts Used

The project demonstrates several important Java concepts:

- Object-Oriented Programming
- Encapsulation
- Model classes
- DAO pattern
- JDBC
- Singleton-style database connection management
- Exception handling
- Input validation
- Prepared statements
- Database CRUD operations

---

## 🧪 Troubleshooting

### MySQL JDBC Driver Not Found

Error:

```text
MySQL JDBC Driver not found!
```

**Solution:** Add MySQL Connector/J to the project's classpath.

### Database Connection Failed

Check:

- MySQL server is running
- Database name is `coinovax`
- Port is `3306`
- Username is correct
- Password is correct

### Table Does Not Exist

If you receive an error similar to:

```text
Table 'coinovax.<table>' doesn't exist
```

the required database tables have not been created.

The uploaded project does not contain a database SQL/schema file, so the schema must be created separately.

### Connection Configuration

Verify:

```java
jdbc:mysql://localhost:3306/coinovax
```

matches your local MySQL configuration.

---

## 🔒 Security Notes

The current source contains database credentials directly in:

```text
DBConnection.java
```

For a production application, move credentials to environment variables or a secure configuration mechanism.

The `User` model also contains password and security-answer fields. For production use, passwords should be stored using a strong password-hashing algorithm rather than plaintext.

---

## 📌 Current Project Scope

Based on the supplied source code, COINOVAX is a **Java + MySQL finance management application** with:

- Authentication-related screens
- User models and DAO
- Income management
- Expense management
- Budget management
- Validation
- Custom exceptions
- JDBC database connectivity

The project is structured as a database-backed Java application rather than a web application.

---

## 👨‍💻 Project

**Project Name:** COINOVAX

**Primary Language:** Java

**Database:** MySQL

**Database Access:** JDBC

**IDE:** IntelliJ IDEA

---

## 📄 License

No explicit license file was included in the supplied project.

If this project is intended for public distribution, add an appropriate license such as MIT, Apache-2.0, or another license that matches the project's intended use.
