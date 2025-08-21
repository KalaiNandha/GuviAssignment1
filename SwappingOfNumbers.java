package controlstatements;

import java.util.Scanner;

public class SwappingOfNumbers {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		
		System.out.println("Before swapping:");

		
		System.out.println("Enter the value of First num:");
		int Fnum=sc.nextInt();
		
		System.out.println("Enter the value of Last num:");
		int Lnum=sc.nextInt();
		
		int temp=0;
		
		temp=Lnum;
		Lnum=Fnum;
		Fnum=temp;
		
		System.out.println("");

		
		System.out.println("After swapping:");
		
		System.out.println("Enter the value of First num:"+Fnum);

		System.out.println("Enter the value of Last num:"+Lnum);

		
		
	}

}
