package com.husen.springcore.employee_notification_hub.repository;

import com.husen.springcore.employee_notification_hub.model.Employee;

public interface EmployeeRepository {

    Employee findById(int id);
}
