package org.tnsif.cg.c2tc.keywords;


class Person{
	private String name;
	private int age;
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	
	public void setAge(int age) {
		this.age = age;
	}
	
	public int getAge() {
		return age;
	}
	
	void displayDetails()
	{
		System.out.println("Name :"+ name);
		System.out.println("Age :"+age);
	}
	
}

public class ThisDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person p1=new Person();
		p1.setName("Karna");
		p1.setAge(30);
		Person p2=new Person();
		p2.setName("Partha");
		p2.setAge(25);
		
		System.out.println("First Person details");
		p1.displayDetails();
		
		System.out.println("Second Person details");
		p2.displayDetails();
		
	}

}
