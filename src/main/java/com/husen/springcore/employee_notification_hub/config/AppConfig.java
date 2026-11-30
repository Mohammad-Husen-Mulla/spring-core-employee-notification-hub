package com.husen.springcore.employee_notification_hub.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(value = {"com.husen.springcore.employee_notification_hub.service",
        "com.husen.springcore.employee_notification_hub.repository",
        "com.husen.springcore.employee_notification_hub.util"})
@PropertySource("classpath:application.properties")
public class AppConfig {
}
