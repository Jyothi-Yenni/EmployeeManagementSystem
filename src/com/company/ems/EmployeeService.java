package com.company.ems;

import java.util.List;

public interface EmployeeService {
 void addEmp(Employee employee);
 boolean updateEmp(int id, double salary, String designation);
 boolean deleteEmp(int id);
 List<Employee> getAllEmp();
 Employee searchEmpById(int id);
}
