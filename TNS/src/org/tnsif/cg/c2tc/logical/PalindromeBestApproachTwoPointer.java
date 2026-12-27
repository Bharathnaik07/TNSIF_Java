package org.tnsif.cg.c2tc.logical;

public class PalindromeBestApproachTwoPointer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="gadag";
		char[] str1=str.toCharArray();
		int right=str1.length-1;
		int left=0;
		boolean ispalindrome=true;
		
		while(left<right) {
			if(str1[left]!=str1[right]) {
				
				ispalindrome=false;
				break;
			}                        
			left++;
			right--;
		}
		System.out.println(ispalindrome?"Palindrome":"Not Palindrome");
		
	}

}
