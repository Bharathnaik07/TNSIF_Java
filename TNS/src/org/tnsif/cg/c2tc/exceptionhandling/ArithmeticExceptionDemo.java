package org.tnsif.cg.c2tc.exceptionhandling;

public class ArithmeticExceptionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1=50/5;
		System.out.println(num1);
		
		int num2=50/10;
		System.out.println(num2);
		
		try {
			int num3=50/0;
			
		}
		catch(ArithmeticException e) {
			System.out.println(e);
		}
		
		int num4=50/25;
		System.out.println(num4);
	}

}
