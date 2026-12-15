package org.tnsif.cgc2tc.userdefinedinput;
import java.util.Scanner;
public class ScannerCharDemo {
	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("enter the string");
		char ch=input.next().charAt(0);
		System.out.println("the first character of the string is :"+ch);
		input.close();
	}

}
