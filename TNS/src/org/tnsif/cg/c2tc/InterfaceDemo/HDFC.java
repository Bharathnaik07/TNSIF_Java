package org.tnsif.cg.c2tc.InterfaceDemo;

public class HDFC implements Bank {
	
	double balance=5000;
	@Override
	public void deposit(double amount) {
		// TODO Auto-generated method stub
		
		
		balance+=amount;
		System.out.println("HDFC: Deposit :"+amount+"Balance :"+balance);
		
	}

	@Override
	public void withdraw(double amount) {
		// TODO Auto-generated method stub
		balance-=amount;
		System.out.println("HDFC: withdraw :"+amount+"Balance: "+balance);
		
				
	}

	@Override
	public double getinterest() {
		// TODO Auto-generated method stub
		return 4.0;
	}

}
