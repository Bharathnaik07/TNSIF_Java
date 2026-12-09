package org.tnsif.cg.c2tc.javabasics;

public class TtypeCastingDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//Implict casting
		//Shopping cart
		
		int quantity=3;
		double pricePerItem=99.50;
		double totalPrice =quantity*pricePerItem;  //int->double
		
		//Explicit casting
		double discount=10.75;
		int roundedDiscount=(int) discount; //double->int
		
		double finalAmount=totalPrice-roundedDiscount;
		
		System.out.println("Online Shopping Summary");
		System.out.println("Items Bought: "+quantity);
		System.out.println("Price per item: "+pricePerItem);
		System.out.println("Total price: "+totalPrice);
		System.out.println("Discount: "+discount);
		System.out.println("Rounded Discount: "+roundedDiscount);
		System.out.println("Final Amount: "+finalAmount);
		
	}

}
