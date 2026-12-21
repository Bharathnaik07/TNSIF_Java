package org.tnsif.cg.c2tc.logical;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="All is Well";
		
		char[] arr=str.toCharArray();
		
		for(int i=arr.length-1;i>=0;i--) {
			System.out.print(str.charAt(i)+" ");   //instead we can use arr[i]
		}
	}

}
