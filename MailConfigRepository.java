package com.notification.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.notification.demo.entity.MailConfig;

public interface MailConfigRepository extends JpaRepository<MailConfig, Long> {
}

