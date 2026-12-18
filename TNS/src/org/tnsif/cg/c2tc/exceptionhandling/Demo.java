package org.tnsif.cg.c2tc.exceptionhandling;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {2,3,4};
				
		try{
			arr[9]=50/0;
			
		}
		catch(ArithmeticException b) {
					System.out.println("ArithmeticException"+b.getMessage());
		}
		catch(ArrayIndexOutOfBoundsException e) {
		System.out.println(e);
	}
		
	}
}

