package org.tnsif.cg.c2tc.statickeyworddemonstration;
class Billutil{
	static double calculateGST(double amount,double gstpercent) {
		return amount*gstpercent/100;
}
	static double getTotal(double amount,double gstpercent) {
		return amount+calculateGST(amount,gstpercent);
	}
}
public class StaticOnMethod {
	public static void main(String[] args) {
		
	
	//no object is created.call with the classname
	System.out.println("item 1 GST:"+Billutil.calculateGST(1000,18));
	System.out.println("Item 1 total :"+Billutil.getTotal(1000,18));
	
	
	System.out.println("Item 2 GST :"+Billutil.calculateGST(500,5));
	System.out.println("Item 2 total :"+Billutil.getTotal(500,5));

	}
}
