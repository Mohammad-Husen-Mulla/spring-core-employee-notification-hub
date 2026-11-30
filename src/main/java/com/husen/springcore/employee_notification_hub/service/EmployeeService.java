package com.husen.springcore.employee_notification_hub.service;

import com.husen.springcore.employee_notification_hub.model.Employee;
import com.husen.springcore.employee_notification_hub.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final NotificationService notificationService;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository, NotificationService notificationService) {
        this.employeeRepository = employeeRepository;
        this.notificationService = notificationService;
    }

    public void onBoardEmployee(int id){
        Employee employee = employeeRepository.findById(id);
        String employeeName = employee.getName();
        String employeeEmail = employee.getEmail();

        String message = "Hi %s,%n Welcome to ABC Technology".formatted(employeeName);

        notificationService.sendNotification(employee,message);
    }
}
