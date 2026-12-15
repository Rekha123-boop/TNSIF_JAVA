package org.tnsif.cg.c2tc.oops;
class bank{
	void getloaninterestrate() {
		System.out.println("general bank interest rate");
	}
	
}
class SBI1 extends bank{
	void getloaninterestrate() {
		System.out.println("sbi interest rate:7%");
	}
}
class HDFC extends bank{
	void getloaninterestrate() {
		System.out.println("hdfc interest rate:7.6%");
	}
}
public class MethodOverriding {
	public static void main(String[] args) {
		SBI1 sbi=new SBI1();
		sbi.getloaninterestrate();
		HDFC hdfc=new HDFC();
		hdfc.getloaninterestrate();
	}
	

}
