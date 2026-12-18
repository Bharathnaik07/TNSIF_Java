package org.tnsif.cg.c2tc.InterfaceDemo;

public class SBI implements Bank {

	double balance=10000;
	
	@Override
	public void deposit(double amount) {
		// TODO Auto-generated method stub
		
		
		balance+=amount;
		System.out.println("SBI: Deposit :"+amount+"Balance :"+balance);
		
	}

	@Override
	public void withdraw(double amount) {
		// TODO Auto-generated method stub
		balance=balance-amount;
		System.out.println("SBI: withdraw: "+amount+"Balance :"+balance);
		
				
	}

	@Override
	public double getinterest() {
		// TODO Auto-generated method stub
		return 4.0;
	}

}
