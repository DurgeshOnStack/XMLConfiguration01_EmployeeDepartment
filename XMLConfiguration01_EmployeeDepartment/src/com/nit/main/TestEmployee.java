package com.nit.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nit.sbeans.Employee;

public class TestEmployee {
public static void main(String[]args) {
	FileSystemXmlApplicationContext ctx= new FileSystemXmlApplicationContext("C:\\Users\\DURGESH TIWARI\\eclipse-workspace\\Spring_App\\EmployeeDepartment\\src\\com\\nit\\config\\applicationContext.xml");
	Employee e= (Employee) ctx.getBean("emp");
	System.out.println(e.toString());
}
}
