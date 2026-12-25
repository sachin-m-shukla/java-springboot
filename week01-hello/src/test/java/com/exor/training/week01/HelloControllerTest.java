package com.exor.training.week01;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(HelloController.class)
class HelloControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    void helloWithDefaultName() throws Exception {
        mvc.perform(get("/hello")).andExpect(status().isOk()).andExpect(content().string("Hello, EXOR!"));
    }

    @Test
    void helloWithRequestParam() throws Exception {
        mvc.perform(get("/hello").param("name", "Stellantis")).andExpect(content().string("Hello, Stellantis!"));
    }

    @Test
    void welcomeWithPathVariable() throws Exception {
        mvc.perform(get("/hello/Team")).andExpect(content().string("Welcome to Spring Boot, Team"));
    }

    @Test
    void statusReturnsJson() throws Exception {
        mvc.perform(get("/status")).andExpect(jsonPath("$.status").value("UP"));
    }
}
