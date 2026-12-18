package org.tnsif.cg.c2tc.exceptionhandling;

public class NullPointerExceptionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		try {
			String str=null;
			System.out.println(str.length());
		}catch(NullPointerException e) {
			System.out.println(e);
		}
		
	}

}
