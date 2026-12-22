package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    CommandLineRunner runDemo(EmployeeRepository repo) {
        return args -> {
            // 1. Insert employees
            repo.save(new Employee(0, "Aarav Sharma", "Engineering", 85000));
            repo.save(new Employee(0, "Priya Nair", "Product", 92000));
            System.out.println("--- After Insert ---");
            repo.findAll().forEach(System.out::println);

            // 2. Fetch by ID
            Employee emp = repo.findById(1);
            System.out.println("--- Find By ID 1 ---");
            System.out.println(emp);

            // 3. Update salary
            repo.updateSalary(1, 95000);
            System.out.println("--- After Update ---");
            System.out.println(repo.findById(1));

            // 4. Delete by ID
            repo.deleteById(2);
            System.out.println("--- After Delete ID 2 ---");
            repo.findAll().forEach(System.out::println);
        };
    }
}
