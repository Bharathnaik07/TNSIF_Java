package org.tnsif.cg.c2tc.oop;

class Employee{
	int employeeId;
	String employeeName;
	String department;
	double salary;
	
	Employee(){
		System.out.println("Default Constructor");
	}
	
	Employee(String employeeName, int employeeId){
		this.employeeName=employeeName;
		this.employeeId=employeeId;
		
	}
	Employee(String employeeName, int employeeId, String department){
		this.employeeName=employeeName;
		this.employeeId=employeeId;
		this.department=department;
	}
	Employee(String employeeName, int employeeId, String department, double salary){
		this.employeeName=employeeName;
		this.employeeId=employeeId;
		this.department=department;
		this.salary=salary;
	}

void display() {
	System.out.println("Employee ID:"+employeeId);
	System.out.println("Employee Name:"+employeeName);
	System.out.println("Employee Department:"+department);
	System.out.println("Employee Salary:"+salary);
	System.out.println("---------------------------------------------");
}
}

public class ConstructorOverloadingDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp1=new Employee();
		Employee emp2=new Employee("Karna",233);
		Employee emp3=new Employee("Ram",293,"IT");
		Employee emp4=new Employee("Raj",283,"Business",100000);
		
		emp1.display();
		emp2.display();
		emp3.display();
		emp4.display();


		
	}

}
