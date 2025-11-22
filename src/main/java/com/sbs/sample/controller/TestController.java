package com.sbs.sample.controller;

import org.springframework.web.bind.annotation.*;

@RestController // JSON 디코딩을 포함하고 있음, 기본적적인 Controller 역할
@RequestMapping("/api/get-api")  // http://localhost:8111/api/get-api
public class TestController {
    @GetMapping("/hello")
    public String getHello() {
        return "Get 방식으로 응답~~~~ : 안녕하세요^^";
    }
    @GetMapping("/variable/{path}")
    public String getVariable(@PathVariable String path) {
        return path;
    }
    @GetMapping("/request-param")
    public String getRequestParam(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String company
    ) {
        return name + " " + email + " " + company;
    }

}
