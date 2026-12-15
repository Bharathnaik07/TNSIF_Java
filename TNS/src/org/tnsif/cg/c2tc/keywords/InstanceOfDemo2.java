package org.tnsif.cg.c2tc.keywords;

class PaymentMethod{
	void makePayment() {
		System.out.println("ProcessingPayment");
	}
}
class CreditCard extends PaymentMethod{
	void swipeCard() {
		System.out.println("Swiping the card");
	}
}
class Paypal extends PaymentMethod{
	void loginToPaypal() {
		System.out.println("Logging into Paypal");
	}
	
}
public class InstanceOfDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PaymentMethod payment=new PaymentMethod();
		
		payment=new Paypal();
		if(payment instanceof CreditCard) {
			CreditCard cc=(CreditCard)payment;
			cc.swipeCard();
		}
		else if(payment instanceof Paypal) {
			Paypal pp=(Paypal)payment;
			pp.loginToPaypal();
		}

	}

}
