package com.example.gatewayservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/fallback")
public class FallbackController {

    @GetMapping("/users")
    public Mono<String> userFallback() {
        return Mono.just("Сервис пользователей временно недоступен. Попробуйте позже.");
    }

    @GetMapping("/notifications")
    public Mono<String> notificationFallback() {
        return Mono.just("Сервис уведомлений временно недоступен.");
    }
}