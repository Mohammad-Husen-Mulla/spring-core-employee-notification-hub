package com.husen.springcore.employee_notification_hub.model;

public class Employee {

    private int id;
    private String name;
    private String email;
    private String phoneNumber;

    public Employee() {
    }

    public Employee(int id, String email, String name,String phoneNumber) {
        this.id = id;
        this.email = email;
        this.name = name;
        this.phoneNumber=phoneNumber;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}
