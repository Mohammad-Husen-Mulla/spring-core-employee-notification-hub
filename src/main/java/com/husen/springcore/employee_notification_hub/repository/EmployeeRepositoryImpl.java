package com.husen.springcore.employee_notification_hub.repository;

import com.husen.springcore.employee_notification_hub.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeRepositoryImpl implements EmployeeRepository{

    private static final List<Employee> employees = List.of(
            new Employee(1,"john@gmail.com","john","123456789"),
            new Employee(2,"mike@gmail.com","mike","12345678")
    );

    @Override
    public Employee findById(int id) {
        return employees.stream().parallel()
                .filter(emp -> emp.getId()==id)
                .findFirst().orElseThrow(()-> new RuntimeException("Emp ID not found"));
    }
}
