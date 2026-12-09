package org.tnsif.cg.c2tc.javabasics;

//Food delivery 
public class DataTypeDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Primitive data types
		int orderId=101;
		double price=299.99;
		boolean isDelivered=false;
		char rating='A';
		float Deliverdistance=5.3f;
		long deliveryBoyMobile=12345678L;
		byte deliverTime=45;
		short resturantID=12;
		
		//Non-Primitive
		String CustomerName="Agastya";
		String[] foodItems= {"Burger","Fries","Joke"};
		
		System.out.println("Order Summary:");
		System.out.println("Customer Name:"+CustomerName);
		System.out.println("OrderId:"+orderId);
		System.out.println("Restaurant Id:"+resturantID);
		System.out.println("Delivery Boy Contact:"+deliveryBoyMobile);
		System.out.println("Food Items:");
		for(String item:foodItems) {
			System.out.println("-"+item);
		}
		System.out.println("Delivery Distance:"+Deliverdistance);
		System.out.println("price:"+price);
		System.out.println("Expected Time:"+deliverTime);
		System.out.println("Is delivered:"+isDelivered);
		System.out.println("Rating:"+rating);
		
				}
		}


