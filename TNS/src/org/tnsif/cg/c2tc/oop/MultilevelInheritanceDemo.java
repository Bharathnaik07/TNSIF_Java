package org.tnsif.cg.c2tc.oop;

class BankAccount1{
	
	double balance=50000;
	void checkBalance() {
		System.out.println("Balance"+balance);
	}
}
class LoanAmount extends BankAccount1{
	double calculateInterest(double loanAmount,double rate) {
		return loanAmount*rate/100;
	}
}
class HomeLoanAmount extends LoanAmount{
	void calculateTotal(double loanAmount,double interest) {
		double total=loanAmount+interest;
		System.out.println("Loan amount"+loanAmount);
		System.out.println("Interest:"+interest);
		System.out.println("Total"+total);
	}
}

public class MultilevelInheritanceDemo {
	public static void main(String[] args) {
		HomeLoanAmount acc=new HomeLoanAmount();
		acc.checkBalance();
		double interest= acc.calculateInterest(100000, 4);
		acc.calculateTotal(100000, interest);
		
	}

}
