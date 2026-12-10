package org.tnsif.cg.c2tc.oop;


class Employee1{
	private String name;
	private int employeeId;
	private float salary;
	
	public void setName(String name) {
		this.name = name;
	}
		public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
		public void setSalary(float salary) {
		this.salary = salary;
	}
		
	public String getName() {
		return name;
	}
	public int getEmployeeId() {
		return employeeId;
	}
	public float getSalary() {
		return salary;
	}
	

}

public class UsingEncapsulation {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee1 emp=new Employee1();
		emp.setEmployeeId(34);
		emp.setName("Karna");
		emp.setSalary(50000);
		
		System.out.println(emp.getEmployeeId());
		System.out.println(emp.getName());
		System.out.println(emp.getSalary());
		
	}

}
