package org.tnsif.cg.c2tc.exceptionhandling;

public class StringIndexOutOfBoundExceptionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Asatya";
		
		try {
			char ch=str.charAt(6);
			System.out.println(ch);
		}catch(Exception e) {
			System.out.println(e);
		}
		
	}

}
