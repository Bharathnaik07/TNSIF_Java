package org.tnsif.cg.c2tc.oop;

class BankAccount{
	double balance=10000;
	void deposit(double amount) {
		if(amount>0) {
			balance+=amount;
			System.out.println("Amount deposited: "+amount);
			System.out.println("Balance: "+balance);
		}else {
			System.out.println("Invalid deposit");
		}
	}
	void withdraw(double amount) {
		if(amount>0 && balance>amount) {
			balance-=amount;
			System.out.println("Amount withdraw: "+amount);
			System.out.println("Balance after withdraw: "+balance);
		}
	}
}

class SavingsAccount extends BankAccount{                             //Child class
	
	void claculateInterest() {
		double rate=0.5;
		double interest=balance*rate/100;
		balance+=interest;
		System.out.println("Interest: "+interest);
		System.out.println("Total balance: "+balance);
	}
	
}

public class SingleLevelInheritanceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SavingsAccount obj=new SavingsAccount();
		obj.deposit(2000);
		obj.withdraw(3000);
		obj.claculateInterest();
	}

}
