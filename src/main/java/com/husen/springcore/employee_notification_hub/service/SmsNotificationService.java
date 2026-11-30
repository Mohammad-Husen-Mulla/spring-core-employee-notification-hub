package com.husen.springcore.employee_notification_hub.service;

import com.husen.springcore.employee_notification_hub.model.Employee;
import org.springframework.stereotype.Service;

@Service
public class SmsNotificationService implements NotificationService{


    @Override
    public void sendNotification(Employee employee, String message) {
        System.out.println("Sms Sent");
        System.out.println("To: "+ employee.getPhoneNumber());
        System.out.println("Message: "+message);
    }
}
