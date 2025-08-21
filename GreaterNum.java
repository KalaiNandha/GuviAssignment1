package controlstatements;

import java.util.Scanner;

public class GreaterNum {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the value of a:");
		int a = sc.nextInt();
		
		System.out.println("Enter the value of b");
		int b = sc.nextInt();
		
		int result1 = a + b;
		
		System.out.println("Addition of a and b is:"+result1);
		System.out.println();
		
		System.out.println("Enter the value of c:");
		int c = sc.nextInt();
		
		System.out.println("Enter the value of d:");
		int d = sc.nextInt();
		
		
		int result2 = c + d;
		
		
		System.out.println("Addition of c and d is:"+result2);
		System.out.println();

		
		if(result1>result2) {
			System.out.println("The sum of a and b is greater than sum of c and d");
		}
		else {
			System.out.println("The sum of c and d is greater than sum of a and b");
			
		}
	}

}
