package com.husen.springcore.employee_notification_hub.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(value = {"com.husen.springcore.employee_notification_hub.service","com.husen.springcore.employee_notification_hub.repository"})
public class AppConfig {
}
