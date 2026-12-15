package org.tnsif.cg.c2tc.oops;

	class Employee1{
		 private String name;
		 private  int employeeid;
		 private  double salary;
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public int getEmployeeid() {
			return employeeid;
		}
		public void setEmployeeid(int employeeid) {
			this.employeeid = employeeid;
		}
		public double getSalary() {
			return salary;
		}
		public void setSalary(double salary) {
			this.salary = salary;
		}
		
	}
	public class UsingEncapsulation {
		public static void main (String[] args) {
			Employee1 emp=new Employee1 ();
			emp.setName("rekha");
			emp.setEmployeeid(123);
			emp.setSalary(30000);
			System.out.println("Employee Name:"+emp.getName() + emp.getEmployeeid()  + emp.getSalary());
			System.out.println("Employee id:"+emp.getEmployeeid());
			System.out.println("salary:"+ emp.getSalary());
			
			
			
		}
	}


