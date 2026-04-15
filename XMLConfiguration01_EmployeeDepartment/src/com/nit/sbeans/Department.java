package com.nit.sbeans;

public class Department {
private int deptId;
private String deptname;
public Department(int deptId, String deptname) {
	super();
	this.deptId = deptId;
	this.deptname = deptname;
}
public String toString() {
	return "Dept ID: "+deptId+
			"\nDept Name: "+deptname;
}
}
