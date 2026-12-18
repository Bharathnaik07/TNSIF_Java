package org.tnsif.cg.c2tc.statickeyworddemonstration;

class Student{
	static String collegeName="TNSIF";
	static int totalStudent=0;
	String name;
	
	Student(String name){
		this.name=name;
		totalStudent++;
	}
	void show() {
		System.out.println("Name: "+name+" & College name: "+collegeName);
	}
}

public class StaticOnVariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student student1=new Student("Karna");
		Student student2=new Student("Dharma");
		student1.show();
		student2.show();
		System.out.println("Total Students: "+Student.totalStudent);
		
	}

}
