# 🚀 Java & Spring Boot | 12-Week Learning Journey

A structured, hands-on learning journey to build practical
backend development skills using Java and Spring Boot.

This repository documents my weekly progress, coding exercises,
REST API development, testing, troubleshooting, and project implementations.

## 🎯 Learning Objectives

- Understand Spring Framework and Spring Boot fundamentals
- Build RESTful APIs using Spring Boot
- Apply Dependency Injection and Inversion of Control
- Implement layered application architecture
- Integrate databases using Spring Data JPA
- Implement validation and exception handling
- Write unit and integration tests
- Develop batch processing applications
- Integrate external REST APIs
- Implement authentication and authorization
- Understand logging, monitoring, and production readiness
- Build a complete backend application

---

## 🛠 Technology Stack

| Technology | Purpose |
|------------|---------|
| Java 21 | Programming language |
| Spring Boot 4.1.x | Application framework |
| Spring Framework | Dependency Injection and IoC |
| Maven | Build and dependency management |
| IntelliJ IDEA | Development IDE |
| Spring Web MVC | REST API development |
| Spring Data JPA | Database integration |
| Hibernate | ORM |
| H2 Database | Development and testing |
| JUnit & Mockito | Automated testing |
| Spring Security | Authentication and authorization |
| Spring Batch | Batch processing |
| Spring Boot Actuator | Monitoring and health checks |
| Git & GitHub | Version control |

---

## 📚 12-Week Learning Roadmap

### Month 1: Foundation

| Week | Topic | Status |
|------|-------|--------|
| 01 | Spring Boot Fundamentals & Dependency Injection | ✅ Completed |
| 02 | REST API Development | ⏳ Planned |
| 03 | Layered Architecture, DTOs & Mapping | ⏳ Planned |
| 04 | Database Integration with Spring Data JPA | ⏳ Planned |

### Month 2: Quality

| Week | Topic | Status |
|------|-------|--------|
| 05 | Request Validation & Exception Handling | ⏳ Planned |
| 06 | Configuration, Profiles & Secrets | ⏳ Planned |
| 07 | Unit, Web & Integration Testing | ⏳ Planned |
| 08 | Spring Batch File Processing | ⏳ Planned |

### Month 3: Ownership

| Week | Topic | Status |
|------|-------|--------|
| 09 | External REST API Integration | ⏳ Planned |
| 10 | Spring Security Fundamentals | ⏳ Planned |
| 11 | Production Readiness & Observability | ⏳ Planned |
| 12 | Mini Hackathon & Final Demonstration | ⏳ Planned |

---

## 📂 Repository Structure

    springboot-12-week-learning-journey/
    │
    ├── README.md
    ├── .gitignore
    ├── pom.xml
    ├── maven-settings-training.xml
    │
    ├── week01-hello/
    │   ├── README.md
    │   ├── pom.xml
    │   └── src/
    │       ├── main/
    │       └── test/
    │
    └── Future weekly modules will be added progressively.

Each weekly module contains its own source code,
Maven configuration, and learning documentation.

---

## ✅ Completed Learning Modules

### Week 01: Spring Boot Fundamentals & Dependency Injection

**Status: Completed**

Topics covered:

- Spring Framework vs Spring Boot
- Spring Boot auto-configuration
- Spring Boot starters
- Embedded web server
- Inversion of Control (IoC)
- Spring Beans and ApplicationContext
- Component scanning
- Constructor-based Dependency Injection
- REST Controller fundamentals
- Spring Boot application execution
- Maven build and troubleshooting

**Hands-on exercise:**

Build a simple Spring Boot REST endpoint demonstrating
controller-to-service communication using Dependency Injection.

**API:**

`GET /purchase-orders/hello`

📖 [View Week 01 Documentation](week01-hello/README.md)

---

## ⚙️ Prerequisites

Before running the applications, install:

1. JDK 21
2. Maven 3.9+
3. IntelliJ IDEA or another Java IDE
4. Git
5. An API testing tool such as Postman or curl

---

## ⚙️ Development Environment Setup

### Prerequisites

Before running the Spring Boot applications, install:

- Java Development Kit (JDK) 21
- IntelliJ IDEA
- Maven 3.9+ (or the Maven version bundled with IntelliJ IDEA)
- Git

### Install IntelliJ IDEA

Download IntelliJ IDEA for Windows:

[Download IntelliJ IDEA](https://www.jetbrains.com/idea/download/?section=windows)

### Configure Java 21

1. Open IntelliJ IDEA.
2. Navigate to **File → Project Structure**.
3. Select **Project → SDK**.
4. Click **Download JDK**.
5. Configure:
    - Version: `21`
    - Vendor: `Microsoft OpenJDK`
6. Click **Download**.
7. Ensure Java 21 is selected as the Project SDK.

### Maven Project Structure

The repository uses a Maven parent project with
individual weekly modules.

    java-springboot/
    │
    ├── pom.xml
    ├── maven-settings-training.xml
    │
    ├── week01-hello/
    │   ├── pom.xml
    │   └── src/
    │
    └── README.md

The parent `pom.xml` and `maven-settings-training.xml`
must remain at the repository root.

### Build the Project

From the repository root, execute:

    mvn -s maven-settings-training.xml clean install

Alternatively, use:

    mvn clean install

The second command uses your default Maven settings.

### Important Development Workflow

Always follow these two steps:

**Step 1: Build the application**

    mvn clean install

**Step 2: Run the Spring Boot application**

    mvn spring-boot:run

When using the custom training settings, pass the
appropriate `-s` option.

### IntelliJ Project Configuration

After cloning the repository:

1. Open the repository root in IntelliJ IDEA.
2. Allow Maven to import the project.
3. Configure JDK 21.
4. Verify that the weekly module is recognized.
5. Build the application before running it.

IDE-generated configuration files such as `.idea/`
and `workspace.xml` are excluded from Git.

This avoids sharing machine-specific paths and
personal development environment settings.

---

## ▶️ Build the Project

Clone the repository:

    git clone YOUR_REPOSITORY_URL

Navigate to the project directory:

    cd springboot-12-week-learning-journey

Build the completed Maven modules:

    mvn -s maven-settings-training.xml clean install

Build only Week 01:

    mvn -s maven-settings-training.xml -pl week01-hello -am verify

The custom Maven settings file maintains a separate
local repository for learning dependencies.

---

## 🧪 Learning Methodology

Each week follows a practical learning approach.

1. Understand the core concepts
2. Explore the relevant Spring annotations
3. Implement a working application
4. Run and test the application
5. Troubleshoot common failures
6. Complete hands-on exercises
7. Document key learning outcomes
8. Commit the completed work to GitHub

---

## 📈 Progress Tracking

- [x] Week 01 - Spring Boot Fundamentals
- [ ] Week 02 - REST API Development
- [ ] Week 03 - Layered Architecture
- [ ] Week 04 - Spring Data JPA
- [ ] Week 05 - Validation
- [ ] Week 06 - Configuration
- [ ] Week 07 - Testing
- [ ] Week 08 - Spring Batch
- [ ] Week 09 - External API Integration
- [ ] Week 10 - Spring Security
- [ ] Week 11 - Production Readiness
- [ ] Week 12 - Final Project

---

## 🔐 Security and Repository Guidelines

This repository is intended for educational purposes.

- No production credentials or API keys
- No confidential business information
- No real customer or employee data
- No environment-specific secrets
- No generated Maven build artifacts
- No IDE-specific project metadata

Local configuration and sensitive files should be
excluded using `.gitignore`.

---

## 🎯 Final Learning Goal

By the end of 12 weeks, the goal is to independently
design, develop, test, secure, and run a Spring Boot
backend application following industry-standard practices.

---

## 📌 Current Progress

**Week 01 completed successfully.**

Next milestone: Week 02 - REST API Development.

---

⭐ This repository will be updated progressively as
each weekly learning module is completed.