package org.tnsif.cg.c2tc.statickeyworddemonstration;
//College Admission
class Student{
	static String collegeName="TNSIF";
	static int totalStudent=0;
	String name;
	Student(String name){
		this.name=name;
		totalStudent++;
	}
	void show() {
		System.out.println("name:"+name+""+"&collegename:"+collegeName);
	}
	
}

public class StaticOnVariable {
	public static void main(String[] args) {
		Student student1=new Student("ravi");
		Student student2=new Student("meena");
		student1.show();
		student2.show();
		System.out.println("total students:"+Student.totalStudent);
		
	}

}
