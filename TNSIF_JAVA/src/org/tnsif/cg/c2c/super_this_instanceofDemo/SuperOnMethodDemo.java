package org.tnsif.cg.c2c.super_this_instanceofDemo;

class patient1{
	String patientID="P201";
	String name="suresh";
	void showBill() {
		System.out.println("patientID:"+patientID);
		System.out.println("name:"+name);
	}
}
class InsuredPatient1 extends patient1{
	String insuranceCompany="Star Health";
	void showBill() {
		super.showBill();
		System.out.println("Insurance:"+insuranceCompany);
	}
}
public class SuperOnMethodDemo {
	public static void main(String[] args) {
	InsuredPatient1 Insp= new InsuredPatient1();
	Insp.showBill();
	}
	
}
