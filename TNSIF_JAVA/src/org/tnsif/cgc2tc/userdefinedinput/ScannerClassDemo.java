package org.tnsif.cgc2tc.userdefinedinput;
import java.util.Scanner;

public class ScannerClassDemo {
	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("enter your name");
		String studentname=input.nextLine();
		System.out.println(studentname);
		System.out.println("enter your age");
		int age=input.nextInt();
		System.out.println("name and age:"+studentname+age);
		input.close();
	}
	
	
}
