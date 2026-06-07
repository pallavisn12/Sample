package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.atomic.AtomicLong;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class GreetingController {

    private final AtomicLong counter = new AtomicLong(0);

    @GetMapping("/greeting")
    public ResponseEntity<Map<String, Object>> greeting(@RequestParam(name = "name", defaultValue = "World") String name) {
        long id = counter.incrementAndGet();
        String content = String.format("Hello, %s!", name);
        return ResponseEntity.ok(Map.of("id", id, "content", content));
    }
}

