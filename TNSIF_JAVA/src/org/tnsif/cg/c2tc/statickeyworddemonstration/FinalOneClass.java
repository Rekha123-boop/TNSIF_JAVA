package org.tnsif.cg.c2tc.statickeyworddemonstration;
final class AdharCard{
	long adharNumber=12345678;
	String name="ravi kumar";
	String dob="15-08-2026";
	void display() {
		System.out.println("Adhar:"+adharNumber);
		System.out.println("Name:"+name);
		System.out.println("DOB:"+dob);
		// if we extend Adharcard class with another class when final is declared it show error
	}
	}
public class FinalOneClass {
	public static void main(String[] args) {
		AdharCard adhar=new AdharCard();
		adhar.display();
}

}
