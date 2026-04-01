<div align="center">

# 🚀 DXSure CRM

### A Full-Stack Web-Based Customer Relationship Management System

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-005C84?style=for-the-badge&logo=mysql&logoColor=white)
![Apache Tomcat](https://img.shields.io/badge/Apache%20Tomcat-F8DC75?style=for-the-badge&logo=apachetomcat&logoColor=black)
![JSP](https://img.shields.io/badge/JSP-007396?style=for-the-badge&logo=java&logoColor=white)
![CSS3](https://img.shields.io/badge/CSS3-1572B6?style=for-the-badge&logo=css3&logoColor=white)

![GitHub repo size](https://img.shields.io/github/repo-size/SujalMhetre/DXSure-CRM-System?style=flat-square)
![GitHub last commit](https://img.shields.io/github/last-commit/SujalMhetre/DXSure-CRM-System?style=flat-square)
![License](https://img.shields.io/badge/license-MIT-green?style=flat-square)

<br/>

> A **web-based CRM system** built with Java Servlets (MVC) for managing clients, vendors, tickets, payments, and petty cash — with role-based access control for Admins and Employees.

---

</div>

## 📌 Table of Contents

- [✨ Features](#features)
- [🛠 Tech Stack](#tech-stack)
- [✅ Prerequisites](#prerequisites)
- [⚙️ Setup Instructions](#setup-instructions)
- [📁 Project Structure](#project-structure)
- [🔑 Default Credentials](#default-credentials)
- [🔮 Future Improvements](#future-improvements)
- [👨‍💻 Author](#author)

---

<a id="features"></a>
## ✨ Features

| Feature | Admin | Employee |
|---|:---:|:---:|
| 👤 Client Management | ✅ | ✅ |
| 🏢 Vendor Management | ✅ | ✅ |
| 🎫 Ticketing System | ✅ | ✅ |
| 💳 Payment Tracking | ✅ | ✅ |
| 💰 Petty Cash Management | ✅ | ✅ |
| 🔐 User Management | ✅ | ❌ |

- **Role-Based Access Control** — Admins get full access; Employees get a restricted, focused view
- **Secure Login System** — Session-based authentication
- **MVC Architecture** — Clean separation of concerns via Java Servlets

---

<a id="tech-stack"></a>
## 🛠 Tech Stack

| Layer | Technology |
|---|---|
| **Backend** | Java Servlets (MVC Pattern) |
| **Frontend** | JSP, HTML5, CSS3 |
| **Database** | MySQL 5.7+ |
| **Server** | Apache Tomcat 9+ |
| **IDE** | Eclipse IDE |

---

<a id="prerequisites"></a>
## ✅ Prerequisites

Before getting started, make sure you have the following installed:

- ☕ **Java JDK 8** or higher
- 🐱 **Apache Tomcat 9+**
- 🐬 **MySQL Server 5.7+**
- 🌑 **Eclipse IDE** (or any Java-compatible IDE)

---

<a id="setup-instructions"></a>
## ⚙️ Setup Instructions

### 1. Clone the Repository

```bash
git clone https://github.com/SujalMhetre/DXSure-CRM-System.git
```

### 2. Import Project into Eclipse

```
File → Import → Existing Projects into Workspace
```
Select the cloned project folder and click **Finish**.

### 3. Set Up the Database

Run the provided SQL script to create and populate the database:

```bash
mysql -u root -p < database/dxsure_crm.sql
```

### 4. Configure Database Connection

Open the following file:

```
src/main/java/com/dxsure/crm/util/DBConnection.java
```

Update the `PASSWORD` field with your MySQL root password:

```java
private static final String PASSWORD = "your_mysql_password";
```

### 5. Add Required JAR Files

```
Right-click Project → Build Path → Add JARs
```
Select all JARs from the `WEB-INF/lib/` directory.

### 6. Deploy on Apache Tomcat

```
Right-click Project → Run As → Run on Server → Choose Apache Tomcat 9+
```

### 7. Access the Application

Open your browser and navigate to:

```
http://localhost:8080/DXSureCRM
```

---

<a id="default-credentials"></a>
## 🔑 Default Credentials

| Role | Username | Password |
|---|---|---|
| 🛡️ Admin | `admin` | `admin123` |
| 👷 Employee | `employee1` | `emp123` |

> ⚠️ **Note:** Change default credentials after first login for security purposes.

---

<a id="project-structure"></a>
## 📁 Project Structure

```
DXSure-CRM-System/
│
├── src/
│   └── main/
│       └── java/com/dxsure/crm/
│           ├── controller/        # Servlet controllers (MVC)
│           ├── model/             # Data models / POJOs
│           └── util/
│               └── DBConnection.java  # Database connection utility
│
├── WebContent/
│   ├── WEB-INF/
│   │   ├── lib/                   # Required JAR dependencies
│   │   └── web.xml                # Servlet mappings & config
│   ├── jsp/                       # JSP view pages
│   └── css/                       # Stylesheets
│
└── database/
    └── dxsure_crm.sql             # Full database schema & seed data
```

---

<a id="future-improvements"></a>
## 🔮 Future Improvements

- [ ] Add **Servlet Filters** for stricter role-based authorization
- [ ] Implement **audit logs** for tracking all user actions
- [ ] Add **search and filter** options across client/vendor lists
- [ ] Optimize UI for **responsive / mobile design**
- [ ] Migrate to **Spring Boot** for scalability
- [ ] Add **REST API** support for frontend decoupling

---

<a id="author"></a>
## 👨‍💻 Author

<div align="center">

**Sujal Mhetre**

*Internship Project | Full-Stack Java Web Development*

[![GitHub](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/SujalMhetre)

</div>

---

<div align="center">

⭐ **If you found this project helpful, please give it a star!** ⭐

</div>