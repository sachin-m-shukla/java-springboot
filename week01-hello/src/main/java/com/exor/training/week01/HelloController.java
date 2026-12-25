package com.exor.training.week01;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Our first REST controller. Spring finds it automatically (component scan)
 * and maps HTTP requests to the methods below.
 */
@RestController
public class HelloController {

    // GET http://localhost:8080/hello              -> Hello, EXOR!
    // GET http://localhost:8080/hello?name=Radhika -> Hello, Radhika!
    @GetMapping("/hello")
    public String hello(@RequestParam(defaultValue = "EXOR") String name) {
        return "Hello, " + name + "!";
    }

    // GET http://localhost:8080/hello/Team -> Welcome to Spring Boot, Team
    @GetMapping("/hello/{name}")
    public String welcome(@PathVariable String name) {
        return "Welcome to Spring Boot, " + name;
    }

    // GET http://localhost:8080/status -> JSON (Spring converts the Map to JSON for us)
    @GetMapping("/status")
    public Map<String, Object> status() {
        return Map.of("app", "week01-hello", "status", "UP", "time", LocalDateTime.now().toString());
    }
}
