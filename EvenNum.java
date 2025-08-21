package controlstatements;

import java.util.Scanner;

public class EvenNum {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the value of a:");
		int a = sc.nextInt();
		
	if(a%2==0) {
		System.out.println("Provided num is Even number");
	}
	else {
		System.out.println("Provided num is Odd number");
	}
	}

}
