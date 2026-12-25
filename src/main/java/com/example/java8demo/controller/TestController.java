package com.example.java8demo.controller;

import com.example.java8demo.dto.TestRequest;
import com.example.java8demo.dto.TestResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** 为测试页面提供服务状态和文本回显。 */
@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/status")
    public TestResponse status() {
        return new TestResponse(HttpStatus.OK, "success", "UP");
    }

    /** 保留原文的首尾空格和换行，方便核对传输结果。 */
    @PostMapping("/echo")
    public ResponseEntity<TestResponse> echo(@RequestBody TestRequest request) {
        if (!StringUtils.hasText(request.getText())) {
            return badRequest("测试内容不能为空");
        }
        return ResponseEntity.ok(new TestResponse(HttpStatus.OK, "success", request.getText()));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<TestResponse> handleInvalidBody() {
        return badRequest("请提交包含 text 字段的 JSON 对象");
    }

    private ResponseEntity<TestResponse> badRequest(String message) {
        return ResponseEntity.badRequest().body(new TestResponse(HttpStatus.BAD_REQUEST, message, null));
    }
}
