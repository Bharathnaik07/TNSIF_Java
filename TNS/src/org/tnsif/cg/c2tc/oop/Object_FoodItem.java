package org.tnsif.cg.c2tc.oop;

public class Object_FoodItem {
	
		//variable
		String name;
		double price;
		String category;
		
		void displayDetails() {
			System.out.println("Food Name:"+name);
			System.out.println("Price"+price);
			System.out.println("Category"+category);
			System.out.println("----------------------------");
		}
		
		public static void main(String[] args) {
			Object_FoodItem item1=new Object_FoodItem();
			item1.name="Veg Burger";
			item1.price=129.44;
			item1.category="fast food";
			
			Object_FoodItem item2=new Object_FoodItem();
			item2.name="Panni pizza";
			item2.price=229.44;
			item2.category="Italian";
			
			Object_FoodItem item3=new Object_FoodItem();
			item3.name="cold coffee";
			item3.price=129.44;
			item3.category="Beverage";
			
			item1.displayDetails();
			item2.displayDetails();
			item3.displayDetails();}
		
	}

			
