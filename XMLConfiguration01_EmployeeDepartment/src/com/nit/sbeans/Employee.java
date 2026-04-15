package com.nit.sbeans;

public class Employee {
private int empId;
private String empName;
private Department department;
public Employee(int empId, String empName, Department department) {
	super();
	this.empId = empId;
	this.empName = empName;
	this.department = department;
}
public String toString() {
	return "EmpID: "+empId+
			"\nEmp Name: "+empName+
			"\nDepartment: "+department;
}
}
