package com.company.ems;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {

	private List<Employee> empList = new ArrayList<>();

	@Override
	public void addEmp(Employee employee) {
		empList.add(employee);
	}

	@Override
	public boolean updateEmp(int id, double salary, String designation) {
		for (Employee emp : empList) {
			if (emp.getId() == id) {
				emp.setSalary(salary);
				emp.setDesignation(designation);
				return true;
			}
		}
		return false;
	}

	@Override
	public boolean deleteEmp(int id) {
		Iterator<Employee> itr = empList.iterator();
		while (itr.hasNext()) {
			Employee emp = itr.next();
			if (emp.getId() == id) {
				itr.remove();
				return true;
			}
		}
		return false;
	}

	@Override
	public List<Employee> getAllEmp() {
		return new ArrayList<>(empList);
	}

	@Override
	public Employee searchEmpById(int id) {
		for (Employee emp : empList) {
			if (emp.getId() == id) {
				return emp;
			}
		}
		return null;
	}

}
