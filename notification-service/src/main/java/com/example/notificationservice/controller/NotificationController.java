package com.example.notificationservice.controller;

import com.example.notificationservice.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final EmailService emailService;

    @PostMapping("/send")
    public void sendManualEmail(@RequestParam String email, @RequestParam String message) {
        emailService.sendEmail(email, "Уведомление", message);
    }
}