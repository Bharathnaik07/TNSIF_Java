package org.tnsif.cg.c2tc.logical;

public class Count {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=87346;
		int count=0;
		
		while(num !=0) {
			num=num/10;
			count ++;
		}
		System.out.println(count);

	}

}
