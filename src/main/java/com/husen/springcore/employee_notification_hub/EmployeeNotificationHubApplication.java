package com.husen.springcore.employee_notification_hub;

import com.husen.springcore.employee_notification_hub.config.AppConfig;
import com.husen.springcore.employee_notification_hub.service.EmployeeService;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class EmployeeNotificationHubApplication {

	public static void main(String[] args) {

		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		EmployeeService service = context.getBean(EmployeeService.class);
		service.onBoardEmployee(1);
	}

}
