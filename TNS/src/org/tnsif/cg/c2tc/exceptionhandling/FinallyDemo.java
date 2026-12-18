package org.tnsif.cg.c2tc.exceptionhandling;

public class FinallyDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int data=2/0;
		}catch(ArithmeticException e) {
			System.out.println(e);
		}
		finally {
			System.out.println("Finally block will get executed");
			
		}
	}

}
