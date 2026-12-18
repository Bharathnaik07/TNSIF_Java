package org.tnsif.cg.c2tc.exceptionhandling;

public class TypesOfErrorsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1=10;
		int num2=20;
		
		int sum=add(num1,num2);
		System.out.println(sum);
	}
		
		public static int add(int num1,int num2) {
		return num1-num2;  //Logical error
	}

}
