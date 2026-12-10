package org.tnsif.cg.c2tc.oops;


abstract class ATM{
	void welcomeMessage() {
		System.out.println("welocme to home page"); //concrete  method
	}
	
	abstract void insertCard();
	abstract void enterpin();
	abstract void withdraw();
	abstract void checkbalance();
	
}

class SBI extends ATM{

	@Override
	void insertCard() {
		System.out.println("card inserted succesfuly");
		// TODO Auto-generated method stub
		
	}

	@Override
	void enterpin() {
		System.out.println("pin enterd succesfully");
		// TODO Auto-generated method stub
		
	}

	@Override
	void withdraw() {
		System.out.println("amount to with draw");
	System.out.println("please collect the cash");
		
		// TODO Auto-generated method stub
		
	}

	@Override
	void checkbalance() {
		System.out.println("your balanced is displayed");
		// TODO Auto-generated method stub
		
	}
	
}
public class AbstractionDemo {
	public static void main(String[] args) {
		ATM sbi=new SBI ();
		sbi.welcomeMessage();
		sbi.insertCard();
		sbi.enterpin();
		sbi.withdraw();
		sbi.checkbalance();
		
	}
	
	

}
