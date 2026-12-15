package org.tnsif.cg.c2tc.oops;

class BAnkAccount1{
	double balance=50000;
	
	void checkBalance() {
			System.out.println("balance:"+balance);
		}
	}
	class LoanAmount extends  BAnkAccount1{
		double calculateInterest(double loanAmount,double rate) {
			return loanAmount*rate/100;
		}
	
}
class HomeLoanAmount extends LoanAmount{
	void calculateTotal(double loanAmount,double interest) {
		double total=loanAmount+interest;
		System.out.println("loan amount:"+loanAmount);
		System.out.println("interset:"+interest);
	     System.out.println("total amount:"+total);
		
	}
}
public class MultiLeveInheritance {
	public static void main(String[] args) {
		HomeLoanAmount obj=new HomeLoanAmount();
		obj.checkBalance();
		double interest=obj.calculateInterest(100000, 4);
		obj.calculateTotal(100000,interest);
		
	}

}

