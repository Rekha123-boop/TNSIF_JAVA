package org.tnsif.cg.c2tc.oops;

class ShopBill{
	double calculateBill (double price)
	{
		return price;
	}
	double calculateBill(double price,int quantity) {
		return price* quantity;
	}
	double calculateBill(double price,int quantity,double discountePercent) {
		double total=price*quantity;
		return total-(total-discountePercent/100);
	}
}
public class MethodOverLoading {
	public static void main(String[] args) {
		ShopBill shopbill=new ShopBill();
		System.out.println("single item bill:"+shopbill.calculateBill(100,8));
		System.out.println("bill for 3 items:"+shopbill.calculateBill(100,3));
		System.out.println("bill with 10% discount:"+shopbill.calculateBill(100,9));
		
	}

}
