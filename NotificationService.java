package com.notification.demo.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.notification.demo.config.DynamicMailSenderFactory;
import com.notification.demo.dto.MailRequest;
import com.notification.demo.entity.MailConfig;
import com.notification.demo.repository.MailConfigRepository;

@Service
public class NotificationService {

    private final MailConfigRepository repo;
    private final DynamicMailSenderFactory factory;

    public NotificationService(MailConfigRepository repo,
                               DynamicMailSenderFactory factory) {
        this.repo = repo;
        this.factory = factory;
    }

    public void sendMail(MailRequest request) {

        MailConfig config = repo.findById(1L)
                .orElseThrow(() -> new RuntimeException("Mail config not found"));

        JavaMailSender mailSender = factory.create(config);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(config.getUsername());
        message.setTo(request.getTomail());
        message.setSubject(request.getSubject());
        message.setText(request.getBody());

        mailSender.send(message);
    }
}

