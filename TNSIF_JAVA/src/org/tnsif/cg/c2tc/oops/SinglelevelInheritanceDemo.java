package org.tnsif.cg.c2tc.oops;
class BankAccount{
	double balance =100000;
	void deposit(double amount) {
		if(amount>0) {
			balance=balance+amount;
			System.out.println("amount deposited:"+amount);
			System.out.println("balance:"+balance);
		}
		else {
			System.out.println("invalid deposite amount");
		}
	}
	void withdraw(double amount) {
		if(amount>0 && amount<=2000) {
			balance=balance-amount;
			System.out.println("amount withdraw:"+amount);
			System.out.println("balance after withdraw:"+balance);
		}
	}
}
class SavingAccount extends BankAccount
{
	void CalculateInterest()
	{
		double rate=5.0;
		double interset=balance*rate/100;
		balance=balance+interset;
		System.out.println("interset:"+interset);
		System.out.println("total balance:"+balance);
		
	}
}
public class SinglelevelInheritanceDemo {
	public static void main(String[]args) {
	SavingAccount obj=new SavingAccount();
	obj.deposit(3000);
	obj.withdraw(2000);
	obj.CalculateInterest();
}
	

}
