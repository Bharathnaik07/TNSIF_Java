package org.tnsif.cg.c2tc.InterfaceDemo;

public class InterfaceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bank b=new SBI();
		Bank c=new HDFC();
		
		b.deposit(1000);
		b.withdraw(2000);
		System.out.println("-----------------------------------------");
		
		c.deposit(1000);
		c.withdraw(2000);
		
	}

}
