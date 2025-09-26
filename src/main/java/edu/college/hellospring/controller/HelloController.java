package edu.college.hellospring.controller;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

@RestController
public class HelloController {

    @GetMapping("/api/v1/hello")
    public String hello() {
        return "Hello, Spring Boot!";
    }

    @GetMapping("/api/v1/greet")
    public Map<String, String> greet(@RequestParam(defaultValue = "World") String name) {
        return Map.of("message", "Hello, " + name + "!");
    }

    @GetMapping("/api/v1/time")
    public Map<String, String> time() {
        return Map.of(
                "message", "Current server time",
                "time", LocalDateTime.now().toString()
        );
    }

    @GetMapping("/api/v1/random")
    public Map<String, Integer> random() {
        int number = ThreadLocalRandom.current().nextInt(1, 101);
        return Map.of("random", number);
    }

    @GetMapping("/api/v1/hello-ru")
    public Map<String, String> helloRu() {
        return Map.of("message", "Привет, Spring Boot!");
    }

    @GetMapping("/api/v1/about")
    public Map<String, String> about() {
        return Map.of(
                "name", "Ансар",
                "group", "ПО2307",
                "hobby", "Танцы"
        );
    }
    @GetMapping("/api/v1/hello/{name}")
    public Map<String, String> helloName(@PathVariable String name) {
        return Map.of("message", "Hello " + name + "!");
    }

    @GetMapping("/api/v1/sum")
    public Map<String, Integer> sum(
            @RequestParam int x,
            @RequestParam int y
    ) {
        return Map.of("sum", x + y);
    }
}
