package com.husen.springcore.employee_notification_hub.util;

import org.springframework.stereotype.Component;

@Component
public class AuditLogger {

    public void log(String action){
        System.out.println(action);
    }
}
