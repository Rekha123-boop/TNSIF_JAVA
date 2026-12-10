package org.tnsif.cg.c2tc.oops;

public class ObjectDemo_FoodItem {
	//variable
	String name;
	double price;
	String category;
	
	void displayaDetails()
	{
		System.out.println("food name"+name);
		System.out.println("price:"+price);
		System.out.println("category:"+category);
		System.out.println("------");
	}

	public static void main(String[] args) {
		
		ObjectDemo_FoodItem item1=new ObjectDemo_FoodItem();
		item1.name="veg burger";
		item1.price=100.99;
		item1.category="fast food";
		
		
		ObjectDemo_FoodItem item2=new ObjectDemo_FoodItem();
		item2.name="pizza";
		item2.price=200.59;
		item2.category="fast food";
		
		item1.displayaDetails();
		item2.displayaDetails();
		
		
	}
}
