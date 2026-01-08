package com.company.ems;

import java.time.LocalDate;
import java.util.List;

public class EmployeeManagementApp {

    public static void main(String[] args) {

        EmployeeService serv = new EmployeeServiceImpl();
        serv.addEmp(new Employee(
                1, "Ravi", 50000, "Developer", "Male",
                LocalDate.of(2022, 1, 15)));

        serv.addEmp(new Employee(
                2, "Sita", 60000, "Tester", "Female",
                LocalDate.of(2021, 3, 10)));

    
        System.out.println("All Employees:");
        List<Employee> empList = serv.getAllEmp();
        for (Employee emp : empList) {
            System.out.println(emp);
        }

        System.out.println("\nSearch by id 1:");
        Employee empById = serv.searchEmpById(2);
        if (empById != null) {
            System.out.println(empById);
        } else {
            System.out.println("Employee not found");
        }

        serv.updateEmp(1, 55000, "Senior Developer");

        System.out.println("\nAfter Update:");
        empList = serv.getAllEmp();
        for (Employee emp : empList) {
            System.out.println(emp);
        }
        serv.deleteEmp(2);

        System.out.println("\nAfter Deletion:");
        empList = serv.getAllEmp();
        for (Employee emp : empList) {
            System.out.println(emp);
        }
    }
}
