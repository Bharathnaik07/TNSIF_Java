package org.tnsif.cg.c2tc.userdefnedinput;

import java.util.Scanner;
public class ScannerAllTheMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input=new Scanner(System.in);
		System.out.println("Enter name:");
		String name=input.nextLine();
		System.out.println("Enter your age");
		int age=input.nextInt();
		System.out.println("Enter your height");
		float height=input.nextFloat();
		System.out.println("Are you student:");
		Boolean isstudent=input.nextBoolean();
		System.out.println("Enter your Adhar number");
		Long adhar=input.nextLong();
		System.out.println("Enter your favourite teacher");
		String teacher=input.nextLine();
		input.nextLine();
		System.out.println("Enter your hobby");
		String hobby=input.nextLine();
		System.out.println("Enter your daily reading time in minute");
		byte time=input.nextByte();
		System.out.println("Enter your CGPA");
		double cgpa=input.nextDouble();
		System.out.println("Enter the number of siblings you have");
		short siblings=input.nextShort();
		
		System.out.println("Enter name: "+name);
		
		System.out.println("Enter your age: "+age);
		
		System.out.println("Enter your height: "+height);
		
		System.out.println("Are you student: "+isstudent);
		
		System.out.println("Enter your Adhar number: "+adhar);
		
		System.out.println("Enter your favourite teacher: "+teacher);
		
		System.out.println("Enter your hobby: "+hobby);
		
		System.out.println("Enter your daily reading time in minute: "+time);
		
		System.out.println("Enter your CGPA: "+cgpa);
		
		System.out.println("Enter the number of siblings you have: "+siblings);
		
		
	}

}
