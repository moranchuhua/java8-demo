package com.example.java8demo.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TestController.class)
class TestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void reportsServiceStatus() throws Exception {
        mockMvc.perform(get("/api/test/status"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data").value("UP"));
    }

    @Test
    void echoesOriginalText() throws Exception {
        mockMvc.perform(post("/api/test/echo").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"text\":\" 你好\\nJava 8 \"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("success"))
                .andExpect(jsonPath("$.data").value(" 你好\nJava 8 "));
    }

    @Test
    void rejectsEmptyOrMalformedRequests() throws Exception {
        for (String body : new String[]{"{}", "{\"text\":\"   \"}", "{", ""}) {
            mockMvc.perform(post("/api/test/echo").contentType(MediaType.APPLICATION_JSON).content(body))
                    .andExpect(status().isBadRequest())
                    .andExpect(jsonPath("$.code").value(400))
                    .andExpect(jsonPath("$.message").isNotEmpty());
        }
    }
}
