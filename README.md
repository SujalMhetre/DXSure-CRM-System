# DXSure CRM — Digital Software Solution

A web-based CRM system built as an internship project for managing clients, vendors, tickets, payments and petty cash.

## Tech Stack
- Java Servlets (MVC)
- JSP + HTML + CSS
- MySQL
- Apache Tomcat

## Setup Instructions

### 1. Database
Run the SQL script:
```
mysql -u root -p < database/dxsure_crm.sql
```

### 2. Configure Database
Open `src/main/java/com/dxsure/crm/util/DBConnection.java` and set your MySQL password.

### 3. Deploy
Import into Eclipse as a Dynamic Web Project, add the JARs from `WEB-INF/lib/` to the build path, and deploy on Apache Tomcat 9+.

## Default Login
| Role | Username | Password |
|------|----------|----------|
| Admin | admin | admin123 |
| Employee | employee1 | emp123 |