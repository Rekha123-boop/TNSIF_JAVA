package org.tnsif.cg.c2tc.javabasics;

public class DataType {
private static final String Customer = null;

public static void main (String[] args) {
	//Primitive datatypes
	int orderId=101;
	double price=299.99;
	boolean isDelivered=false;
	char rating='A';
	float Deliverydistance=5.3f;
	long deliveryBoyMobile=9876543210L;
	byte DeliveryTime=45;
	short resurantId=12;
	
	//non-primative
	String CustomerName="rekha";
	String[] foodItems= {"burger","firce","cocke"};
	System.out.println("order summary");
	System.out.println("Customer Name:"+ CustomerName);
	System.out.println("OrderID:"+orderId);
	String resturantID = null;
	System.out.println("RestaurantID:"+resturantID);
	System.out.println("Delivery Boy Contact:"+deliveryBoyMobile);
	System.out.println("Food items:");
	for(String item:foodItems) {
		System.out.println("-"+item);
		System.out.println("Total price"+price);
		String deliverTime = null;
		System.out.println("Excepeted Time:"+deliverTime);
		System.out.println("Is Delievered"+isDelivered);
		System.out.println("Rating"+rating);
	}
	
	

}
}
