package org.tnsif.cg.c2tc.javabasics;

public class TypeCasting {
	public static void main (String[] args) {
		int quanity=3;
		double pricePerItem=99.50;
		double quantity = 0;
		double totalPrice=quantity*pricePerItem;
		double discount=10.75;
		int roundedDiscount=(int)discount;
		double finalAmount=totalPrice-roundedDiscount;
		System.out.println("online shopping summary");
		System.out.println("Items Bought"+quantity);
		System.out.println("price per item"+pricePerItem);
		System.out.println("total price:"+totalPrice);
		System.out.println("discount:"+discount);
		System.out.println("roundedDiscount:"+roundedDiscount);
		System.out.println("finalAmount:"+finalAmount);
		
	}
	

}
