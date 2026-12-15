package org.tnsif.cg.c2tc.oop;

class ShopBill{
	double calculatebill(double price) {
		return price;
	}
	double calculatebill(double price,int quantity) {
		return price*quantity;
	}
	double calculatebill(double price,int quantity,double discountPercent) {
		double total=price*quantity;
		return total-(total-discountPercent/100);
	}
}

public class MethodOverloadingDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ShopBill shopbill=new ShopBill();
		System.out.println("Single item Bill: "+shopbill.calculatebill(100));
		System.out.println("Bill for 3 items: "+shopbill.calculatebill(100,3));
		System.out.println("Bill with 10% discount: "+shopbill.calculatebill(100,3,10));
	}

}
