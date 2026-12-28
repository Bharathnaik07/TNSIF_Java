package org.tnsif.cg.c2tc.logical;

public class FibonacciNumbers {

	public static void main(String[] args) {
		int a = 0, b = 1;
		int n = 7;               // how many terms to print

		for (int i = 0; i < n; i++) {
		    System.out.print(a + " ");

		    int next = a + b;    // add the previous two
		    a = b;               // b becomes the older value
		    b = next; 
		}
		
	}

}
