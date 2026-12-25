# Week 01 - Spring Boot Fundamentals & Dependency Injection

## 📌 Overview

This module introduces the fundamental concepts of
Spring Boot and the Spring Framework.

The primary objective is to understand how Spring
manages application components using Inversion of
Control (IoC) and Dependency Injection (DI).

The hands-on exercise demonstrates how to create
a Spring Boot application with a REST Controller
and Service layer.

**Learning Status:** ✅ Completed

---

## 🎯 Learning Objectives

By completing this module, I learned to:

1. Understand Spring Framework vs Spring Boot
2. Explain Spring Boot auto-configuration
3. Understand Spring Boot starters
4. Explain Inversion of Control (IoC)
5. Understand Spring Beans
6. Understand ApplicationContext
7. Implement constructor-based Dependency Injection
8. Create a REST Controller
9. Build and run a Spring Boot application
10. Identify and troubleshoot dependency-related errors

---

# 1. Spring Framework vs Spring Boot

## Spring Framework

Spring Framework provides infrastructure for
building Java applications.

Important capabilities include:

- Dependency Injection
- Inversion of Control
- Bean lifecycle management
- Transaction management
- Web application development
- Data access integration

## Spring Boot

Spring Boot simplifies Spring application development.

It provides:

- Auto-configuration
- Starter dependencies
- Embedded web servers
- Simplified application setup
- Externalized configuration
- Production-ready monitoring capabilities

### Key Difference

Spring Framework provides the building blocks.

Spring Boot simplifies their configuration and setup.

---

# 2. Inversion of Control (IoC)

Inversion of Control is a design principle where
the framework manages object creation and dependencies.

### Traditional Java

Without Spring, application code creates objects manually.

Example:

    GreetingService service = new GreetingService();

### Using Spring

Spring creates and manages objects through its
IoC container.

Classes can be registered as Spring-managed components.

Example:

    @Service
    public class GreetingService {
    }

Spring manages the lifecycle of this service.

### Key Learning

Instead of manually creating every dependent object,
we allow Spring to manage object creation and wiring.

---

# 3. Spring Beans

A Spring Bean is an object managed by the Spring
IoC container.

Common annotations:

| Annotation | Purpose |
|------------|---------|
| @Component | General Spring-managed component |
| @Service | Business logic component |
| @Repository | Data access component |
| @Controller | Spring MVC controller |
| @RestController | REST API controller |
| @Configuration | Configuration class |
| @Bean | Declares a bean through a method |

By default, Spring beans use singleton scope.

This means one bean instance is shared within
the application context for that bean definition.

---

# 4. ApplicationContext

ApplicationContext is Spring's IoC container.

It is responsible for:

- Creating Spring Beans
- Managing dependencies
- Injecting required objects
- Managing bean lifecycle
- Providing application configuration

### Example

A REST Controller depends on a Service.

Spring creates the Service and injects it
into the Controller.

The Controller does not need to create
the Service manually.

---

# 5. Dependency Injection

Dependency Injection allows a class to receive
its dependencies from outside rather than
creating them internally.

Common approaches include:

1. Constructor Injection
2. Setter Injection
3. Field Injection

## Recommended: Constructor Injection

Example:

    @Service
    public class GreetingService {

        public String hello() {
            return "Hello Spring Boot!";
        }
    }

Controller:

    @RestController
    @RequestMapping("/purchase-orders")
    public class PurchaseOrderController {

        private final GreetingService greetingService;

        public PurchaseOrderController(
                GreetingService greetingService) {

            this.greetingService = greetingService;
        }

        @GetMapping("/hello")
        public String hello() {
            return greetingService.hello();
        }
    }

### Why Constructor Injection?

- Dependencies are explicit
- Supports final fields
- Improves testability
- Reduces hidden dependencies
- Makes required dependencies clear
- Helps detect dependency issues during startup

When a class has one constructor,
Spring can inject its dependencies automatically
without requiring @Autowired.

---

# 6. Spring Boot Application Entry Point

A Spring Boot application starts through
the main method.

Example:

    @SpringBootApplication
    public class HelloApplication {

        public static void main(String[] args) {

            SpringApplication.run(
                HelloApplication.class,
                args
            );
        }
    }

### @SpringBootApplication

This annotation combines:

- @SpringBootConfiguration
- @EnableAutoConfiguration
- @ComponentScan

It enables Spring Boot to configure the application
and discover Spring-managed components.

---

# 7. Hands-on Exercise

## Exercise: Create a Hello REST API

### Objective

Create a Spring Boot REST endpoint using:

- Spring Boot
- REST Controller
- Service
- Constructor Injection

### API Endpoint

Method:

    GET

Endpoint:

    /purchase-orders/hello

Local URL:

    http://localhost:8080/purchase-orders/hello

### Expected Result

HTTP Status:

    200 OK

Example response:

    Hello Spring Boot!

The response text depends on the actual
GreetingService implementation.

---

# 8. Application Request Flow

The application follows this flow:

    Client / Browser
          |
          v
    Embedded Web Server
          |
          v
    PurchaseOrderController
          |
          v
    GreetingService
          |
          v
    Response returned to client

### Explanation

1. Client sends an HTTP GET request.
2. Embedded server receives the request.
3. Spring MVC routes it to the Controller.
4. Controller calls the injected Service.
5. Service generates the response.
6. Controller returns the response to the client.

### Key Learning

The Controller handles HTTP requests.

The Service handles application logic.

Spring manages the dependency between them.

---

# 9. Maven Project Structure

    week01-hello/
    │
    ├── README.md
    ├── pom.xml
    │
    └── src/
        ├── main/
        │   ├── java/
        │   └── resources/
        │
        └── test/
            └── java/

### Important Files

| File | Purpose |
|------|---------|
| pom.xml | Maven dependencies and build configuration |
| Main application class | Starts Spring Boot |
| Controller class | Handles HTTP requests |
| Service class | Contains application logic |
| application.properties/yml | Application configuration |
| Test classes | Automated testing |

---

# 10. Build the Application

From the repository root:

    mvn -s maven-settings-training.xml -pl week01-hello -am clean install

Alternatively, build without cleaning:

    mvn -s maven-settings-training.xml -pl week01-hello -am verify

The second command is useful when investigating
Windows file-locking issues in generated build folders.

---

# 11. Run the Application

Navigate to the Week 01 module:

    cd week01-hello

Start Spring Boot:

    mvn -s ../maven-settings-training.xml spring-boot:run

Alternatively, run the main application class
directly from IntelliJ IDEA.

Once started, the application should listen
on the configured server port.

The default Spring Boot HTTP port is 8080.

---

# 12. Test the REST API

Open a second terminal.

Execute:

    curl -i http://localhost:8080/purchase-orders/hello

Expected HTTP status:

    HTTP/1.1 200

The response body contains the greeting returned
by the Service.

The -i option displays HTTP response headers
along with the response body.

---

# 13. Troubleshooting and Learning

During the initial project setup, several
Maven and IntelliJ configuration issues were explored.

## Issue 1: Maven Child Module Not Found

### Cause

The Maven parent POM referenced a module
whose directory or pom.xml was not located
at the expected relative path.

### Resolution

Corrected the project folder structure and
Maven module declaration.

Example:

    <modules>
        <module>week01-hello</module>
    </modules>

### Learning

Maven module declarations must match
the actual project directory structure.

---

## Issue 2: Maven POM Not Found

### Cause

Maven was executed from a directory where
the specified pom.xml could not be found.

### Resolution

Corrected the working directory and
verified the POM location.

### Learning

The Maven -f option requires a valid
POM file path.

---

## Issue 3: Maven Clean Failure

### Error

    Failed to delete target/classes

### Possible Causes

- Files locked by a running process
- IDE background activity
- File synchronization
- Windows filesystem restrictions

### Resolution

Stopped active processes and removed
generated build files before rebuilding.

### Learning

The target directory contains generated
build output and can be recreated by Maven.

---

## Issue 4: IntelliJ Run Configuration

### Problem

The application Run icon was initially unavailable.

### Checks

- Maven module imported correctly
- Java source folder recognized
- Compatible JDK configured
- Main application class available
- Spring Boot application entry point defined

### Learning

A successful Maven build and IntelliJ's
project configuration are separate concerns.

---

# 14. Dependency Injection Troubleshooting Exercise

### Scenario

Remove the @Service annotation from
GreetingService.

### Expected Behavior

The application may fail during startup because
Spring cannot find a required GreetingService bean.

### Reason

Without the annotation or another bean registration,
Spring does not automatically register the service.

### Resolution

Restore @Service and restart the application.

### Learning

Constructor Injection allows Spring to detect
missing required dependencies during startup.

---

# 15. Week 01 Completion Checklist

- [x] Understand Spring vs Spring Boot
- [x] Learn Spring Boot fundamentals
- [x] Understand IoC and Spring Beans
- [x] Learn Dependency Injection
- [x] Understand constructor injection
- [x] Configure Maven project structure
- [x] Build Spring Boot application
- [x] Run Spring Boot application
- [x] Complete Week 01 hands-on exercise
- [x] Troubleshoot Maven configuration issues

---

# 16. Key Takeaways

1. Spring Boot simplifies Spring application setup.
2. IoC allows Spring to manage object creation.
3. Spring Beans are managed by ApplicationContext.
4. Constructor Injection makes dependencies explicit.
5. REST Controllers handle incoming HTTP requests.
6. Service classes contain application logic.
7. Maven manages dependencies and project builds.
8. Understanding startup errors is essential for debugging.

---

# 17. Next Learning Module

## Week 02 - REST API Development

Upcoming topics:

- HTTP methods
- GET, POST, PUT, DELETE
- RequestMapping and GetMapping
- Path variables
- Query parameters
- Request bodies
- HTTP status codes
- REST API testing

The next module will extend the knowledge
gained from Week 01.

---

## ✅ Week 01 Status

**Completed**

Spring Boot application setup, execution,
Dependency Injection fundamentals, and
hands-on exercises completed successfully.