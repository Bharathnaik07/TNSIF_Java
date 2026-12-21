package org.tnsif.cg.c2tc.logical;

public class PalindromeOrNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="gadag";
		String s="";
		
		char[] arr=str.toCharArray();
		
		for(int i=arr.length-1;i>=0;i--) {
			
			s+=arr[i];
		}
		
		if(str==s) {
			System.out.println("Palindrome");
		}
		System.out.println("Not a Palindrome");
		
	}

}
