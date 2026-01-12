package com.company.ems;

import java.time.LocalDate;
import java.util.Optional;

public class EmployeeManagementApp {

    public static void main(String[] args) {

        EmployeeService service = new EmployeeServiceImpl();

        Employee e1 = new Employee(1, "Ram", "Developer", 30000,
                Gender.MALE, LocalDate.now());

        Employee e2 = new Employee(2, "Sita", "Tester", 25000,
                Gender.FEMALE, LocalDate.now());

        System.out.println("Add e1: " + service.addEmp(e1));
        System.out.println("Add e2: " + service.addEmp(e2));

        Employee e3 = new Employee(1, "Ravi", "HR", 20000,
                Gender.MALE, LocalDate.now());

        System.out.println("Add duplicate ID: " + service.addEmp(e3));

        // Search by ID
        Optional<Employee> empOpt = service.searchEmpById(1);
        empOpt.ifPresent(emp ->
                System.out.println("Found by ID:\n" + emp)
        );

        // Search by Name
        System.out.println("\nSearch by name Sita:");
        service.searchEmpByName("Sita")
                .forEach(System.out::println);

        // Update
        System.out.println("\nUpdate salary: " +
                service.updateEmp(1, 40000, "Senior Developer"));

        // Delete
        System.out.println("Delete employee: " +
                service.deleteEmp(2));

        // Get All Employees
        System.out.println("\nAll Employees:");
        service.getAllEmp().forEach(System.out::println);
    }
}
