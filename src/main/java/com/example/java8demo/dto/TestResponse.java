package com.example.java8demo.dto;

import org.springframework.http.HttpStatus;

/** 测试接口的 JSON 响应。 */
public class TestResponse {

    private final int code;
    private final String message;
    private final String data;

    public TestResponse(HttpStatus status, String message, String data) {
        this.code = status.value();
        this.message = message;
        this.data = data;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public String getData() {
        return data;
    }
}
