package com.company.ems;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {

    boolean addEmp(Employee employee);
    boolean updateEmp(int id, double salary, String designation);
    boolean deleteEmp(int id);
    Optional<Employee> searchEmpById(int id);
    List<Employee> searchEmpByName(String name);
    List<Employee> getAllEmp();
}
