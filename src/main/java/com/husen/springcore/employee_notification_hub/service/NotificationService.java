package com.husen.springcore.employee_notification_hub.service;

import com.husen.springcore.employee_notification_hub.model.Employee;

public interface NotificationService {

    void sendNotification(Employee employee,String message);
}
