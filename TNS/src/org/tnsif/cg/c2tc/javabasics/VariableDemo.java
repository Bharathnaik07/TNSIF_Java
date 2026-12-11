package org.tnsif.cg.c2tc.javabasics;

public class VariableDemo {
	
	int a=10;                               //instance variable
	void display() {
		String Msg="hello";                 //local variable
		System.out.println(Msg);
	}
	
	static String Message="hello friends";     //static variable
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		VariableDemo obj=new VariableDemo();
		System.out.println(obj.a);
		obj.display();
		System.out.println(Message);

	}

}
