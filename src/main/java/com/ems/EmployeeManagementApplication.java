package com.ems;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmployeeManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(EmployeeManagementApplication.class, args);
        System.out.println("\n✅ Employee Management System running!");
        System.out.println("🌐 Open: http://localhost:8080");
        System.out.println("🗄️  H2 Console: http://localhost:8080/h2-console\n");
    }
}
