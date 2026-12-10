package org.tnsif.cg.c2tc.oop;

abstract class ATM{
	void welcomeMessage() {     //concrete method
		System.out.println("Welcome to ATM");
	}
	abstract void insertCard();  //abstract class
	abstract void enterpin();
	abstract void withDraw();
	abstract void checkBalance();
}

class SBI extends ATM{

	@Override
	void insertCard() {
		// TODO Auto-generated method stub
		System.out.println("Card inserted successfully");
	}

	@Override
	void enterpin() {
		// TODO Auto-generated method stub
		System.out.println("Enter your pin");
		
	}

	@Override
	void withDraw() {
		// TODO Auto-generated method stub
		System.out.println("Enter the amount to withdraw");
		
	}

	@Override
	void checkBalance() {
		// TODO Auto-generated method stub
		System.out.println("Bank Balance");
		
	}
	
}

public class AbstractionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ATM acc=new SBI();
		acc.welcomeMessage();
		acc.insertCard();
		acc.enterpin();
		acc.withDraw();
		acc.checkBalance();
		

	}

}
