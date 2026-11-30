package com.husen.springcore.employee_notification_hub.service;

import com.husen.springcore.employee_notification_hub.model.Employee;
import com.husen.springcore.employee_notification_hub.repository.EmployeeRepository;
import com.husen.springcore.employee_notification_hub.util.AuditLogger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final NotificationService notificationService;

    private final AuditLogger auditLogger;

    @Value("${company.name}")
    private String companyName;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository, @Qualifier("smsNotificationService") NotificationService notificationService, AuditLogger auditLogger) {
        this.employeeRepository = employeeRepository;
        this.notificationService = notificationService;
        this.auditLogger = auditLogger;
    }

    public void onBoardEmployee(int id){
        Employee employee = employeeRepository.findById(id);
        String employeeName = employee.getName();
        String employeeEmail = employee.getEmail();

        String message = "Hi %s,%n Welcome to %s".formatted(employeeName,companyName);

        notificationService.sendNotification(employee,message);

        auditLogger.log("Notification send to "+employee.getId());


    }
}
