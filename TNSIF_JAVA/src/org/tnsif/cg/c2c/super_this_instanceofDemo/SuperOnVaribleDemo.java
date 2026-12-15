package org.tnsif.cg.c2c.super_this_instanceofDemo;
class patient{
	double cosultationfee=500;
}
class InsuredPatient extends patient{
	double consultationfee=100;
	void showfee() {
		System.out.println("fee with insurance:"+consultationfee);
		System.out.println("normal fee:"+super.cosultationfee);
	}
}
public class SuperOnVaribleDemo {
	public static void main(String[] args) {
		InsuredPatient insuredpatient=new InsuredPatient();
		insuredpatient.showfee();
		
	}

}
