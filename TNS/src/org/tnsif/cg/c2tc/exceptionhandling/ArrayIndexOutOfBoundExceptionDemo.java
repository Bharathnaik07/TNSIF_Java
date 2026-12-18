package org.tnsif.cg.c2tc.exceptionhandling;

public class ArrayIndexOutOfBoundExceptionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] num= {1,2,3,4};
		
		try {
			System.out.println(num[4]);
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e);
		}
	}

}
