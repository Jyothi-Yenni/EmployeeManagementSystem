package com.company.ems;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeServiceImpl implements EmployeeService {

    private Map<Integer, Employee> empMap = new HashMap<>();

    @Override
    public boolean addEmp(Employee employee) {

        if (employee.getId() <= 0 ||
            employee.getSalary() < 0 ||
            employee.getName() == null || employee.getName().isBlank() ||
            employee.getDesignation() == null || employee.getDesignation().isBlank()) {
            return false;
        }
        if (empMap.containsKey(employee.getId())) {
            return false;
        }

        empMap.put(employee.getId(), employee);
        return true;
    }

    @Override
    public boolean updateEmp(int id, double salary, String designation) {

        if (salary < 0 || designation == null || designation.isBlank()) {
            return false;
        }

        Employee emp = empMap.get(id);
        if (emp == null) {
            return false;
        }

        emp.setSalary(salary);
        emp.setDesignation(designation);
        return true;
    }

    @Override
    public boolean deleteEmp(int id) {
        return empMap.remove(id) != null;
    }

    @Override
    public List<Employee> getAllEmp() {
        return new ArrayList<>(empMap.values());
    }

    @Override
    public Optional<Employee> searchEmpById(int id) {
        return Optional.ofNullable(empMap.get(id));
    }   
    public List<Employee> searchEmpByName(String name) {

        if (name == null || name.isBlank()) {
            return Collections.emptyList();
        }

        return empMap.values()
                .stream()
                .filter(emp -> emp.getName().equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }
}
