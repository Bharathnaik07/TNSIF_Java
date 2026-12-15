package org.tnsif.cg.c2tc.userdefnedinput;

import java.util.Scanner;

public class ScannerClassDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input=new Scanner(System.in);
		
		System.out.println("Enter Name:");
		String sudentName=input.nextLine();
		System.out.println(sudentName);
		
		System.out.println("Enter your age:");
		int age=input.nextInt();
		System.out.println(age);
		input.close();
		

	}

}
