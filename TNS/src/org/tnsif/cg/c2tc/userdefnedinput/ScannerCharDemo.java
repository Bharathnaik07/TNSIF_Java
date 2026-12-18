package org.tnsif.cg.c2tc.userdefnedinput;


import java.util.Scanner;
public class ScannerCharDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input=new Scanner(System.in);
		System.out.println("Enter String you want");
		char a=input.next().charAt(2);
		System.out.println("The third character of the String is->"+a);
		input.close();
	}

}
