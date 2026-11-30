package com.husen.springcore.employee_notification_hub.service;

import com.husen.springcore.employee_notification_hub.model.Employee;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class EmailNotificationService implements NotificationService{


    @Override
    public void sendNotification(Employee employee, String message) {
        System.out.println("Email Sent");
        String empEmail = employee.getEmail();
        System.out.printf("to: %s%n", empEmail);
        System.out.printf("message: %s%n",message);
    }
}
