package org.tnsif.cg.c2tc.logical;

public class PalindromeWithoutSpace {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="All is Well";
		String s="";
		
		char[] arr=str.toCharArray();
		
		for(int i=arr.length-1;i>=0;i--) {
			if(arr[i]==' ')             //" " represent String and ' ' represent char
			{
				continue;
			}
			
			s+=arr[i];
		}
		System.out.println(s);
		
	}

}
