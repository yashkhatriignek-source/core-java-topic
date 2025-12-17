package com.trainning.coreJava;

public class EncapsulationTest {

	private int empId;
	private String empName;
	private int empAge;
	
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	
	public int getEmpAge() {
		return empAge;
	}
	public void setEmpAge(int empAge) {
		this.empAge = empAge;
	}
	
	public void setEmpId(int empId) {
		this.empId=empId;
	}
	public int getEmpId() {
		return empId;
	}
	
	
	public static void main(String[] args) {
		
		EncapsulationTest e1 = new EncapsulationTest();
		e1.setEmpId(1123);
		e1.setEmpName("Yash");
		e1.setEmpAge(21);
		
		System.out.print("Name : " + e1.getEmpName() + " Age : " + e1.getEmpAge());
	   }
	}

