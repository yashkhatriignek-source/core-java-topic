package com.trainning.coreJava;

public class InstanceVariable {
	
	// this instance variable
	   public String name;
	   private double salary;

	   public InstanceVariable (String empName,double empsalary) {
	      name = empName;
	      salary = empsalary;
	   }

	   public void printEmp() {
	      System.out.println("name  : " + name );
	      System.out.println("salary :" + salary);
	   }
	
}
