package com.company.ems;

import java.time.LocalDate;

public class Employee {

	private int id;
	private String name;
	private double salary;
	private String designation;
	private String gender;
	private LocalDate doj;

	public Employee(int id, String name, double salary, String designation, String gender, LocalDate doj) {
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.designation = designation;
		this.gender = gender;
		this.doj = doj;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public LocalDate getDoj() {
		return doj;
	}

	public void setDoj(LocalDate doj) {
		this.doj = doj;
	}

	@Override
	public String toString() {
		return "empId=" + id + ",name=" + name + ",sal=" + salary + ",designat=" + designation + ",gen="
				+ gender + ",doj=" + doj;
	}
}
