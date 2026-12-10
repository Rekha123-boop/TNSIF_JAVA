package org.tnsif.cg.c2tc.oops;


	
	class Employee{
		String name;
		int id;
		double salary;
		void displayDetails()
		{
			System.out.println("Employee name:" +name);
			System.out.println("ID:" +id);
			System.out.println("Salary:" +salary);
		}
	}
	
	public class BeforeEncapsulation {
		public static void main(String[] args) {
			Employee emp=new Employee();
			emp.name="Dahood";
			emp.id=101;
			emp.salary=60000;
	emp.displayDetails();
		}

	}
	

