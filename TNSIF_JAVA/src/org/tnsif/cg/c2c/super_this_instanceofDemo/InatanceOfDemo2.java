package org.tnsif.cg.c2c.super_this_instanceofDemo;
class PaymentMethod{
	void makePayment() {
		System.out.println("processing paymet");
	}
}
class CreditCard extends PaymentMethod{
	void swipeCard() {
		System.out.println("swiping the card");
	}
}
class Paypal extends PaymentMethod{
	void loginToPaypal(){
		System.out.println("logging into paypal");
	}
}
public class InatanceOfDemo2 {
	public static void main(String[] args) {
		PaymentMethod Payment=new PaymentMethod();
		Payment=new CreditCard();
		if (Payment instanceof CreditCard) {
			CreditCard cc=(CreditCard)Payment;
			cc.swipeCard();
		}
		else {
			Paypal pp= (Paypal)Payment;
			pp.loginToPaypal();
		}
		
		
	}

}
