package com.notification.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.notification.demo.dto.ApiResponse;
import com.notification.demo.dto.MailRequest;
import com.notification.demo.service.NotificationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @PostMapping("/sendNotification")
    public ResponseEntity<ApiResponse> sendMail(
            @Valid @RequestBody MailRequest request) {

        try {
            service.sendMail(request);
            return ResponseEntity.ok(
                    new ApiResponse("SUCCESS", "Email sent successfully", null)
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse("FAILED", null, "Unable to send email"));
        }
    }
}
